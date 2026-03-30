package com.foodbridge.foodbridge.repository;

import com.foodbridge.foodbridge.entity.FoodDonation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodDonationRepository extends JpaRepository<FoodDonation, Long> {
}