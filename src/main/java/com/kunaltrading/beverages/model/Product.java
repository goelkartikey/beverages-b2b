package com.kunaltrading.beverages.model;

import jakarta.persistence.*;
import lombok.*;

@Entity                          // Tells JPA: map this class to a DB table
@Table(name = "products")        // The table will be named "products"
@Getter @Setter                  // Lombok auto-generates getters & setters
@NoArgsConstructor               // Lombok: generates empty constructor
@AllArgsConstructor              // Lombok: generates full constructor
@Builder                         // Lombok: lets us do Product.builder().name("x").build()
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment ID
    private Long id;

    @Column(nullable = false)
    private String name;          // e.g. "Mango Juice 1L"

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private Double pricePerUnit;  // Wholesale price per unit

    @Column(nullable = false)
    private Integer stockQuantity;

    private String imageUrl;      // We'll add upload later

    @Enumerated(EnumType.STRING)  // Store enum as text in DB, not number
    private Category category;

    // Enum inside the same file for now
    public enum Category {
        JUICE, WATER, SODA, ENERGY_DRINK, DAIRY, OTHER
    }
}