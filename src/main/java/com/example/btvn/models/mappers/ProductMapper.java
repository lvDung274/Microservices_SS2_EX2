package com.example.btvn.models.mappers;


import com.example.btvn.models.dto.response.ProductResponse;
import com.example.btvn.models.entities.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse toResponseDTO(Product entity);

}
