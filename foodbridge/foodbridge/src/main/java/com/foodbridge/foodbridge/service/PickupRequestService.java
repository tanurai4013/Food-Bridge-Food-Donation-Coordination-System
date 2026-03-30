package com.foodbridge.foodbridge.service;

import com.foodbridge.foodbridge.entity.PickupRequest;
import com.foodbridge.foodbridge.entity.FoodDonation;
import com.foodbridge.foodbridge.repository.PickupRequestRepository;
import com.foodbridge.foodbridge.repository.FoodDonationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PickupRequestService {

    private final PickupRequestRepository repository;
    private final FoodDonationRepository donationRepository;

    // Constructor Injection
    public PickupRequestService(PickupRequestRepository repository,
                                FoodDonationRepository donationRepository) {
        this.repository = repository;
        this.donationRepository = donationRepository;
    }

    @Transactional
    public PickupRequest createRequest(PickupRequest request) {

        // 1. Set pickup request status
        request.setStatus("REQUESTED");

        // 2. Save pickup request
        PickupRequest savedRequest = repository.save(request);

        // 3. Fetch related donation
        FoodDonation donation = donationRepository.findById(request.getDonationId())
                .orElseThrow(() -> new RuntimeException("Donation not found"));

        // 4. Update donation status
        donation.setStatus("REQUESTED"); // BEST PRACTICE for MVP

        // 5. Save updated donation
        donationRepository.save(donation);

        return savedRequest;
    }

    // ✅ GET ALL REQUESTS
    public List<PickupRequest> getAllRequests() {
        return repository.findAll();
    }

    // ✅ ACCEPT REQUEST (OPTIONAL FEATURE)
    public PickupRequest acceptRequest(Long id) {

        // 1. Get request
        PickupRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // 2. Update request status
        request.setStatus("ACCEPTED");

        // 3. Get donation
        FoodDonation donation = donationRepository.findById(request.getDonationId())
                .orElseThrow(() -> new RuntimeException("Donation not found"));

        // 4. Update donation status
        donation.setStatus("ACCEPTED");

        // 5. Save donation
        donationRepository.save(donation);

        // 6. Save request
        return repository.save(request);
    }
}