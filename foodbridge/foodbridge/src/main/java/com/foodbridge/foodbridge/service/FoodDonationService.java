package com.foodbridge.foodbridge.service;

import com.foodbridge.foodbridge.entity.FoodDonation;
import com.foodbridge.foodbridge.repository.FoodDonationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodDonationService {

    private final FoodDonationRepository repository;

    public FoodDonationService(FoodDonationRepository repository) {
        this.repository = repository;
    }

    public FoodDonation createDonation(FoodDonation donation) {
        donation.setStatus("AVAILABLE");
        return repository.save(donation);
    }

    public List<FoodDonation> getAllDonations() {
        return repository.findAll();
    }

    public FoodDonation getDonationById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteDonation(Long id) {
        repository.deleteById(id);
    }
}