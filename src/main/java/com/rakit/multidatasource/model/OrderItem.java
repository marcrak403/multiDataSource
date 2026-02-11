package com.rakit.multidatasource.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @Column(name = "product_name")
    private String productName;

    private BigDecimal price;

    private Integer quantity;

    public OrderItem(Order order, String productName, BigDecimal price, Integer quantity) {
        this.order = order;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
}
