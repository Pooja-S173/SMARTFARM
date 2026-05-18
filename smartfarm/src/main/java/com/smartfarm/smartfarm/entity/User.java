package com.smartfarm.smartfarm.entity;

//package com.smartfarm.smartfarm.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String name;
    private String email;
    private String role; 
    private String password;

    public User() {}

    // Getters & Setters
}
