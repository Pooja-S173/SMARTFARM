package com.smartfarm.smartfarm.entity;

//package com.smartfarm.smartfarm.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "crops")
public class Crop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cropId;

    private String cropName;
    private int quantity;
    private double price;

    public Crop() {}

    // Getters & Setters
}
