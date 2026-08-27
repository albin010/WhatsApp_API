package com.example.whatsapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor; // 1. Add import
import lombok.NonNull;            // 2. Add import

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull // 4. Mark as required
    @Column(nullable = false)
    private String phoneNumber;

    @NonNull // 5. Mark as required
    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer loyaltyPoints = 0;

    private String membershipType;

    private Boolean active = true;
}
