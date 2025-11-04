package org.example.micoproduct.services;

import org.example.micoproduct.dto.ProductReqDto;
import org.example.micoproduct.dto.ProductResDto;

public interface ProductService {
    ProductResDto getProductById(Long id);
    ProductResDto addProduct(ProductReqDto productReqDto);
    ProductResDto updateProduct(Long id, ProductReqDto productReqDto);
    void deleteProduct(Long id);

}