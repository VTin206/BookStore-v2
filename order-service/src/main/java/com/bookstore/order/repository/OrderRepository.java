package com.bookstore.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookstore.order.domain.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
