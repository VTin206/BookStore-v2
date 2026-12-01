package com.bookstore.order.domain;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Getter
@Table(name = "order_items")
public class OrderItem {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private int quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    protected OrderItem() {}

    public OrderItem(
        BigDecimal unitPrice,
        Long productId,
        String productName,
        int quantity,
        Order order
    ) {
        if(unitPrice == null || unitPrice.signum() <= 0) {
            throw new IllegalArgumentException("giá sản phẩm không được nhỏ hơn 0");
        }

        if(quantity <= 0) {
            throw new IllegalArgumentException("Số lượng tồn kho không phù hợp");
        }

        this.unitPrice = unitPrice;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.order = order;
    }

    public BigDecimal caculateSubtotal() {
        return unitPrice.multiply(
            BigDecimal.valueOf(quantity)
        );
    }
}
