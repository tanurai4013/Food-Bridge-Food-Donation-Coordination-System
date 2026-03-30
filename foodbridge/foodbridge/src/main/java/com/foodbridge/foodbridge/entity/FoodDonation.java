package com.foodbridge.foodbridge.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "food_donations")
public class FoodDonation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String foodName;

    private int quantity;

    private String location;

    private LocalDateTime expiryTime;

    private String description;

    @Column(name = "status")
    private String status;

    @ManyToOne
    @JoinColumn(name = "donor_id")
    private User donor;
}