package com.example.reddis1;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // can stay Long

    private String name;

    private String description;

    // Only include this if you want a constructor without ID
    public Product(String name, String description) {
        this.name = name;
        this.description = description;
    }
}
