package com.bookstore.product.application;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.bookstore.product.domain.Product;
import com.bookstore.product.dto.CreateProductRequest;
import com.bookstore.product.dto.ProductResponse;
import com.bookstore.product.dto.UpdatePriceRequest;
import com.bookstore.product.mapper.ProductMapper;
import com.bookstore.product.repository.ProductRepository;


@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Transactional
    public ProductResponse create(CreateProductRequest request) {
        Product product = new Product(request.name(), request.price());
        return productMapper.toResponse(productRepository.save(product));
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        Product product = findProduct(id);
        return productMapper.toResponse(product);
    }

    @Transactional
    public ProductResponse updatePrice(Long id, UpdatePriceRequest request) {
        Product product = findProduct(id);
        product.changePrice(request.price());
        return productMapper.toResponse(productRepository.save(product));
    }

    private Product findProduct(Long id) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Không tìm thấy sản phẩm!"
            ));
        return product;
    }
}
