package com.example.reddis1;

public class ProductMapper {

    public static Product toEntity(ProductRequestDto dto) {
        return new Product(dto.getName(), dto.getDescription());
    }

    public static ProductResponseDto toResponseDTO(Product product) {
        return new ProductResponseDto(product.getId(), product.getName(), product.getDescription());
    }

}
