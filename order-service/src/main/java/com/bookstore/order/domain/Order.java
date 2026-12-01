package com.bookstore.order.domain;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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

    protected Order() {}

    public static Order create() {
        Order order = new Order();
        order.status = OrderStatus.PENDING;
        
        return order;
    }

    public void updateStatus(OrderStatus nextStatus) {
        if(!this.status.canTransitionTo(nextStatus)) {
            throw new IllegalStateException(
                "Can't transition from " + this.status + " to " + nextStatus
            );
        }
        this.status = nextStatus;
    }
}
