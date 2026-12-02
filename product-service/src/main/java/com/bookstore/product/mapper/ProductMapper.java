package com.bookstore.product.mapper;

import org.springframework.stereotype.Component;

import com.bookstore.product.domain.Product;
import com.bookstore.product.dto.ProductResponse;

@Component
public class ProductMapper {
    public ProductResponse toResponse(Product product) {
        return ProductResponse.builder()
            .id(product.getId())
            .name(product.getName())
            .price(product.getPrice())
            .build();
    }
}
