package com.bookstore.order.client;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class MockProductClient implements ProductClient {
    @Override
    public ProductResponse findById(Long productId) {
        if (!Long.valueOf(1L).equals(productId)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Product not found"
            );
        }

        return new ProductResponse(
            productId,
            "Clean Code",
            new BigDecimal("250000")
        );
    }
}
