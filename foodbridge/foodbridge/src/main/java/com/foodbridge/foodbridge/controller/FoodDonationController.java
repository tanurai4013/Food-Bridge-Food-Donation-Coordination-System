package com.foodbridge.foodbridge.controller;

import com.foodbridge.foodbridge.entity.FoodDonation;
import com.foodbridge.foodbridge.service.FoodDonationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/donations")
public class FoodDonationController {

    private final FoodDonationService service;

    public FoodDonationController(FoodDonationService service) {
        this.service = service;
    }

    @PostMapping
    public FoodDonation createDonation(@RequestBody FoodDonation donation) {
        return service.createDonation(donation);
    }

    @GetMapping
    public List<FoodDonation> getAllDonations() {
        return service.getAllDonations();
    }

    @GetMapping("/{id}")
    public FoodDonation getDonation(@PathVariable Long id) {
        return service.getDonationById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDonation(@PathVariable Long id) {
        service.deleteDonation(id);
    }
}