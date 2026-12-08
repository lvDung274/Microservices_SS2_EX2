package com.example.btvn.models.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal importPrice;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal sellPrice;

    @Column(nullable = false)
    private Integer stockQuantity;
}
