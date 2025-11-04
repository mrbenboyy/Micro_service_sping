package org.example.micoproduct.web;

import org.example.micoproduct.dto.ProductReqDto;
import org.example.micoproduct.dto.ProductResDto;
import org.example.micoproduct.mappers.ProductMapper;
import org.example.micoproduct.services.ProductService;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    final ProductService productService;
    final ProductMapper mapper;

    public ProductController(ProductService productService, ProductMapper mapper) {
        this.productService = productService;
        this.mapper = mapper;
    }


    @GetMapping("/{id}")
    public ProductResDto findById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping("/add")
    public ProductResDto add(@RequestBody ProductReqDto product) {

        return productService.addProduct(product);
    }
    @PutMapping("/update/{id}")
    public ProductResDto update(
            @PathVariable Long id,
            @RequestBody ProductReqDto productReqDto) {
        return productService.updateProduct(id, productReqDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
