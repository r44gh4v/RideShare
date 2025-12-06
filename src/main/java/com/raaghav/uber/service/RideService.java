package com.raaghav.uber.service;

import com.raaghav.uber.dto.RideRequestDto;
import com.raaghav.uber.exception.BadRequestException;
import com.raaghav.uber.exception.NotFoundException;
import com.raaghav.uber.model.Ride;
import com.raaghav.uber.model.User;
import com.raaghav.uber.repository.RideRepository;
import com.raaghav.uber.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;

    public RideService(RideRepository rideRepository, UserRepository userRepository) {
        this.rideRepository = rideRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username).orElseThrow(() -> new NotFoundException("User not found"));
    }

    public Ride createRide(RideRequestDto dto) {
        User user = getCurrentUser();
        Ride ride = new Ride();
        ride.setUserId(user.getId());
        ride.setPickupLocation(dto.getPickupLocation());
        ride.setDropLocation(dto.getDropLocation());
        ride.setStatus("REQUESTED");
        return rideRepository.save(ride);
    }

    public List<Ride> getMyRides() {
        User user = getCurrentUser();
        return rideRepository.findByUserId(user.getId());
    }

    public List<Ride> getAvailableRides() {
        return rideRepository.findByStatus("REQUESTED");
    }

    public Ride acceptRide(String rideId) {
        User driver = getCurrentUser();
        Ride ride = rideRepository.findById(rideId).orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!"REQUESTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride is not available");
        }

        ride.setDriverId(driver.getId());
        ride.setStatus("ACCEPTED");
        return rideRepository.save(ride);
    }

    public Ride completeRide(String rideId) {
        Ride ride = rideRepository.findById(rideId).orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!"ACCEPTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride cannot be completed unless accepted");
        }

        ride.setStatus("COMPLETED");
        return rideRepository.save(ride);
    }
}