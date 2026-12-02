package com.bookstore.order.client;

public interface ProductClient {
    ProductResponse findById(Long productId);
}