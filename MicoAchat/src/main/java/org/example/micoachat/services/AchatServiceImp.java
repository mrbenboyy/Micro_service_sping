package org.example.micoachat.services;

import jakarta.persistence.EntityNotFoundException;
import org.example.micoachat.dto.AchatReqDto;
import org.example.micoachat.dto.AchatResDto;
import org.example.micoachat.dto.ProductDto;
import org.example.micoachat.entities.Achat;
import org.example.micoachat.mapper.AchatMapper;
import org.example.micoachat.repositories.AchatRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AchatServiceImp implements AchatService{

    private final AchatRepo repo;
    private final AchatMapper mapper;
    private final WebClient webClient;

    public AchatServiceImp(AchatRepo repo, AchatMapper mapper, WebClient webClient) {
        this.repo = repo;
        this.mapper = mapper;
        this.webClient = webClient;
    }
    @Override
    public AchatResDto getAchatById(Long id) {
        Optional<Achat> achat = repo.findById(id);
        if(achat.isPresent()) {
            Achat achatEntity = achat.get();
            AchatResDto achatResDto = mapper.toDto(achatEntity);
            List<ProductDto> productDtos = recupererListeProduits(achatEntity.getProductIds());
            // Calcul du total avec conversion de devise
            achatResDto.setProducts(productDtos);
            return achatResDto;
        } else {
            throw new EntityNotFoundException("Achat not found");
        }
    }

    @Override
    public AchatResDto addAchat(AchatReqDto achatReqDto) {
        Achat achat = mapper.toEntity(achatReqDto);
        calculerTotalAvecConversion(achat, null);
        AchatResDto achatResDto = mapper.toDto(repo.save(achat));
        List<ProductDto> productDtos = recupererListeProduits(achat.getProductIds());
        // Calcul du total avec conversion de devise
        achatResDto.setProducts(productDtos);
        return achatResDto;
    }

    @Override
    public AchatResDto updateAchat(Long id, AchatReqDto achatReqDto) {
        Achat existingAchat = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Achat not found with id: " + id));

        // Mettre à jour les champs de l'achat existant
        mapper.updateEntityFromDto(achatReqDto, existingAchat);

        // Recalculer le total
        calculerTotalAvecConversion(existingAchat, null);

        AchatResDto achatResDto = mapper.toDto(repo.save(existingAchat));
        List<ProductDto> productDtos = recupererListeProduits(existingAchat.getProductIds());
        achatResDto.setProducts(productDtos);

        return achatResDto;
    }

    @Override
    public void deleteAchat(Long id) {
        if (!repo.existsById(id)) {
            throw new EntityNotFoundException("Achat not found with id: " + id);
        }
        repo.deleteById(id);
    }
    private void calculerTotalAvecConversion(Achat achat, AchatResDto achatResDto) {
        List<ProductDto> productDtos = recupererListeProduits(achat.getProductIds());
        Double totalEuro = calculerTotalEuro(productDtos);
        // Conversion vers la devise souhaitée
        if (!"EUR".equals(achat.getCurrency())) {
            Double tauxChange = webClient.get()
                    .uri("https://v6.exchangerate-api.com/v6/f0b293e8e1c4e81e8af01c57/latest/EUR")
                    .retrieve()
                    .bodyToMono(String.class)
                    .map(response -> {
                        return extractTauxChange(response, achat.getCurrency());
                    })
                    .block();

            if (tauxChange != null) {
                achat.setTotal(totalEuro * tauxChange);
                if (achatResDto != null) {
                    achatResDto.setTotal(totalEuro * tauxChange);
                }
            }
        } else {
            achat.setTotal(totalEuro);
            if (achatResDto != null) {
                achatResDto.setTotal(totalEuro);
            }
        }
    }
    private List<ProductDto> recupererListeProduits(List<Long> productIds) {
        List<ProductDto> productDtos = new ArrayList<>();
        for (Long productId : productIds) {
            ProductDto productDto = webClient.get()
                    .uri("http://localhost:8081/api/products/" + productId)
                    .retrieve()
                    .bodyToMono(ProductDto.class)
                    .block();
            productDtos.add(productDto);
        }
        return productDtos;
    }

    private Double calculerTotalEuro(List<ProductDto> productDtos) {
        Double totalEuro = 0.0;
        for (ProductDto productDto : productDtos) {
            totalEuro += (productDto.getPrice() != null ? productDto.getPrice() : 0.0);
        }
        return totalEuro;
    }

    private Double extractTauxChange(String jsonResponse, String currency) {
        // Implémentation simplifiée pour extraire le taux de change
        // À adapter selon la structure exacte de l'API ExchangeRate
        try {
            // Exemple: supposons que la réponse contient {"rates":{"USD":1.2,"GBP":0.9}}
            String searchKey = "\"" + currency + "\":";
            int startIndex = jsonResponse.indexOf(searchKey) + searchKey.length();
            int endIndex = jsonResponse.indexOf(",", startIndex);
            if (endIndex == -1) endIndex = jsonResponse.indexOf("}", startIndex);

            String tauxString = jsonResponse.substring(startIndex, endIndex);
            return Double.parseDouble(tauxString);
        } catch (Exception e) {
            return 1.0; // Taux par défaut en cas d'erreur
        }
    }

}
