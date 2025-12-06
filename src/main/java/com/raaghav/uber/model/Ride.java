package com.raaghav.uber.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "rides")
public class Ride {
    @Id
    private String id;
    private String userId;      // Passenger
    private String driverId;    // Driver (Nullable)
    private String pickupLocation;
    private String dropLocation;
    private String status;      // REQUESTED, ACCEPTED, COMPLETED
    private LocalDateTime createdAt = LocalDateTime.now();
}
