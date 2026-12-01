package com.bookstore.product.domain;

import java.math.BigDecimal;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity 
@Getter
@Table(name = "products") 
public class Product {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private BigDecimal price;

    protected Product() {}
    public Product(String name, BigDecimal price) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name is required!");
        }

        this.name = name;
        changePrice(price);
    }

    public void changePrice(BigDecimal newPrice) {
        if(newPrice == null || newPrice.signum() <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero!");
        }
        this.price = newPrice;
    }
}
