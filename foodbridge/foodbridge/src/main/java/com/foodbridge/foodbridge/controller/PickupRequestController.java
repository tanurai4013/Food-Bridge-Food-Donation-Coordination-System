package com.foodbridge.foodbridge.controller;

import com.foodbridge.foodbridge.entity.PickupRequest;
import com.foodbridge.foodbridge.service.PickupRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/pickup")
public class PickupRequestController {

    private final PickupRequestService service;

    public PickupRequestController(PickupRequestService service) {
        this.service = service;
    }

    @PostMapping("/request")
    public PickupRequest requestPickup(@RequestBody PickupRequest request) {
        return service.createRequest(request);
    }

    @GetMapping
    public List<PickupRequest> getAllRequests() {
        return service.getAllRequests();
    }
    @PutMapping("/accept/{id}")
    public PickupRequest acceptPickup(@PathVariable Long id) {
        return service.acceptRequest(id);
    }
}