package com.raaghav.uber.repository;

import com.raaghav.uber.model.Ride;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RideRepository extends MongoRepository<Ride, String> {
    List<Ride> findByStatus(String status); // For drivers to find REQUESTED
    List<Ride> findByUserId(String userId); // For users to see history
}
