package com.bookstore.order.domain;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;

@Entity 
@Getter
@Table(name = "orders")
public class Order {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    @Version 
    private Long version; //Op lock

    protected Order() {}

    public static Order create() {
        Order order = new Order();
        order.status = OrderStatus.PENDING;
        
        return order;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    } //đảm bảo bên ngoài không tự ý clear orderitem

    public void updateStatus(OrderStatus nextStatus) {
        if(nextStatus == OrderStatus.CONFIRMED && items.isEmpty()) {
            throw new IllegalStateException("Cannot confirm an empty order");
        }

        if(!this.status.canTransitionTo(nextStatus)) {
            throw new IllegalStateException(
                "Can't transition from " + this.status + " to " + nextStatus
            );
        }
        this.status = nextStatus;
    }

    public void addItem(
        Long productId,
        String productName,
        BigDecimal unitPrice,
        int quantity
    ) {
        if(status != OrderStatus.PENDING) {
            throw new IllegalStateException("Cannot add items when the order is not pending");
        }
        OrderItem orderItem = new OrderItem(
            unitPrice,
            productId,
            productName,
            quantity,
            this
        );
        
        items.add(orderItem);
    }

    public BigDecimal calculateTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for(OrderItem item : items) {
            total = total.add(item.caculateSubtotal());
        }
        return total;

    }
}
