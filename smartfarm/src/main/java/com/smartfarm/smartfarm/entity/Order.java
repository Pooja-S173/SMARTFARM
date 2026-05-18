package com.smartfarm.smartfarm.entity;

//package com.smartfarm.smartfarm.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private Long userId;
    private Long cropId;
    private int quantity;
    private double totalPrice;

    public Order() {}

    // Getters & Setters
}
