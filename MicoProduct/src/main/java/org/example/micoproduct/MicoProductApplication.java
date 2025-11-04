package org.example.micoproduct;

import org.example.micoproduct.dto.ProductReqDto;
import org.example.micoproduct.dto.ProductResDto;
import org.example.micoproduct.mappers.ProductMapper;
import org.example.micoproduct.repositories.ProductRepo;
import org.example.micoproduct.services.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;


@SpringBootApplication
public class MicoProductApplication {
    @Bean
    WebClient webClient() {
        return WebClient.builder().build();
    }

    public static void main(String[] args) {
        SpringApplication.run(MicoProductApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(ProductRepo productRepo, ProductMapper productMapper, ProductService productService) {
        return args -> {
            ProductReqDto productReqDto = ProductReqDto.builder()
                    .productName("Lenovo")
                    .cat("PC")
                    .price(4000.50)
                    .build();
            productRepo.save(productMapper.toEntity(productReqDto));
            ProductReqDto productReqDto1 = ProductReqDto.builder()
                    .productName("Infinix")
                    .cat("PHONE")
                    .price(800.99)
                    .build();
            productRepo.save(productMapper.toEntity(productReqDto1));

            //---------------------Test-----------------
            ProductResDto product = productService.getProductById(1L);
            System.out.println(product);

        };

    }
}
