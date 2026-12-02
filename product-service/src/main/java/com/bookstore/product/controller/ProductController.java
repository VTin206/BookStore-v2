package com.bookstore.product.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.product.application.ProductService;
import com.bookstore.product.dto.CreateProductRequest;
import com.bookstore.product.dto.ProductResponse;
import com.bookstore.product.dto.UpdatePriceRequest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/products")
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@Valid @RequestBody CreateProductRequest request) {
        return productService.create(request);
    }


    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable("id") Long id) {
        return productService.findById(id);
    }

    @PatchMapping("/{id}/price")
    public ProductResponse updatePrice(
        @PathVariable("id") Long id,
        @Valid @RequestBody UpdatePriceRequest request
    ) {
        return productService.updatePrice(id, request);
    }

}
