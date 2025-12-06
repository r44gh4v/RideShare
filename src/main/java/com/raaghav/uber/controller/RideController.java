package com.raaghav.uber.controller;

import com.raaghav.uber.dto.RideRequestDto;
import com.raaghav.uber.model.Ride;
import com.raaghav.uber.service.RideService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    // USER: Create Ride
    @PostMapping("/rides")
    public Ride createRide(@Valid @RequestBody RideRequestDto request) {
        return rideService.createRide(request);
    }

    // USER: View History
    @GetMapping("/user/rides")
    public List<Ride> getUserRides() {
        return rideService.getMyRides();
    }

    // DRIVER: View Requests
    @GetMapping("/driver/rides/requests")
    public List<Ride> getPendingRides() {
        return rideService.getAvailableRides();
    }

    // DRIVER: Accept Ride
    @PostMapping("/driver/rides/{rideId}/accept")
    public Ride acceptRide(@PathVariable String rideId) {
        return rideService.acceptRide(rideId);
    }

    // BOTH: Complete Ride
    @PostMapping("/rides/{rideId}/complete")
    public Ride completeRide(@PathVariable String rideId) {
        return rideService.completeRide(rideId);
    }
}