package com.example.reddis1;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public ProductResponseDto createProduct(ProductRequestDto dto) {
        Product product = ProductMapper.toEntity(dto);
        Product saved = repository.save(product);
        return ProductMapper.toResponseDTO(saved);
    }


    @CachePut(value = "product", key = "#id")
    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {
        Optional<Product> existingOpt = repository.findById(id);
        if (existingOpt.isEmpty()) {
            throw new RuntimeException("Product not found");
        }
        Product existing = existingOpt.get();
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        return ProductMapper.toResponseDTO(repository.save(existing));
    }

    @CacheEvict(value = "product", key = "#id")
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

    public ProductResponseDto getProductById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return ProductMapper.toResponseDTO(product);
    }

    @Cacheable(value = "products", key = "#page + '-' + #size")
    public List<ProductResponseDto> getAllProducts(int page, int size) {
        Page<Product> products = repository.findAll(PageRequest.of(page, size));
        return products.stream().map(ProductMapper::toResponseDTO).collect(Collectors.toList());
    }
}
