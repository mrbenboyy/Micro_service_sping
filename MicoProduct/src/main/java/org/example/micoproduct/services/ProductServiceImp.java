package org.example.micoproduct.services;

import jakarta.persistence.EntityNotFoundException;
import org.example.micoproduct.dto.ProductReqDto;
import org.example.micoproduct.dto.ProductResDto;
import org.example.micoproduct.entities.Product;
import org.example.micoproduct.mappers.ProductMapper;
import org.example.micoproduct.repositories.ProductRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Optional;



@Service
public class ProductServiceImp implements ProductService{

    final ProductRepo repo;
    final ProductMapper mapper;
    final WebClient webClient;
    private final ProductRepo productRepo;


    public ProductServiceImp(ProductRepo repo, ProductMapper mapper, WebClient webClient, ProductRepo productRepo) {
        this.repo = repo;
        this.mapper = mapper;
        this.webClient = webClient;
        this.productRepo = productRepo;
    }

    @Override
    public ProductResDto getProductById(Long id) {
        Optional<Product> product = repo.findById(id);
        if(product.isPresent()){
            Product product1 = product.get();
            ProductResDto productResDto = mapper.toDto(product1);
            return productResDto;
        }else{
            throw new EntityNotFoundException("Product not found");
        }
    }

    @Override
    public ProductResDto addProduct(ProductReqDto productReqDto) {
        return mapper.toDto(productRepo.save(mapper.toEntity(productReqDto)));
    }

    @Override
    public ProductResDto updateProduct(Long id, ProductReqDto productReqDto) {
        Product existingProduct = productRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        // Mise à jour des champs
        existingProduct.setProductName(productReqDto.getProductName());
        existingProduct.setCat(productReqDto.getCat());
        existingProduct.setPrice(productReqDto.getPrice());

        Product updatedProduct = productRepo.save(existingProduct);
        return mapper.toDto(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepo.existsById(id)) {
            throw new EntityNotFoundException("Product not found");
        }
        productRepo.deleteById(id);
    }
}
