package org.example.micoproduct.mappers;


import org.example.micoproduct.dto.ProductReqDto;
import org.example.micoproduct.dto.ProductResDto;
import org.example.micoproduct.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper {

    Product toEntity(ProductReqDto productReqDtoReqDto);
    ProductResDto toDto(Product product);
}
