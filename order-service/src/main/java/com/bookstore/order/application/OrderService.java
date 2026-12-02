package com.bookstore.order.application;

import org.springframework.stereotype.Service;

import com.bookstore.order.client.ProductClient;
import com.bookstore.order.client.ProductResponse;
import com.bookstore.order.domain.Order;
import com.bookstore.order.dto.CreateOrderRequest;
import com.bookstore.order.repository.OrderRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    public OrderService(
        OrderRepository orderRepository,
        ProductClient productClient
    ) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }

    @Transactional
    public Long createOrder(CreateOrderRequest request) {
        ProductResponse product = productClient.findById(request.productId());
        Order order = Order.create();
        order.addItem(product.id(), product.name(), product.price(), request.quantity());
        return orderRepository.save(order).getId();
    }
}
