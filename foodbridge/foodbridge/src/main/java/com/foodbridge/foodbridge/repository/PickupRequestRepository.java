package com.foodbridge.foodbridge.repository;

import com.foodbridge.foodbridge.entity.PickupRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PickupRequestRepository extends JpaRepository<PickupRequest, Long> {
}