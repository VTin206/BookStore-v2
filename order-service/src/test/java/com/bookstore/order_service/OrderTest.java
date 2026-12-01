package com.bookstore.order_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.bookstore.order.domain.Order;
import com.bookstore.order.domain.OrderStatus;

public class OrderTest {
    @Test
    void shouldCalculateTotal() {

        Order order = Order.create();

        order.addItem(
            1L,
            "Clean Code",
            new BigDecimal("250000"),
            2
        );

        order.addItem(
            2L,
            "Effective Java",
            new BigDecimal("300000"),
            1
        );

        assertEquals(
            0,
            new BigDecimal("800000")
                .compareTo(order.calculateTotal())
        );
    }

    @Test
    void shouldRejectEmptyOrderConfirmation() {

        Order order = Order.create();

        assertThrows(
            IllegalStateException.class,
            () -> order.updateStatus(
                OrderStatus.CONFIRMED
            )
        );
    }

    @Test
    void shouldRejectAddingItemToConfirmedOrder() {

        Order order = Order.create();

        order.addItem(
            1L,
            "Clean Code",
            new BigDecimal("250000"),
            1
        );

        order.updateStatus(OrderStatus.CONFIRMED);

        assertThrows(
            IllegalStateException.class,
            () -> order.addItem(
                2L,
                "Effective Java",
                new BigDecimal("300000"),
                1
            )
        );
    }
}
