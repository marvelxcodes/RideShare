package com.marvelxcodes.rideshare.model;

import java.util.Date;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("Ride")
public class RideModel {

    @Id
    UUID id;

    UUID userId;
    UUID driverId = null;
    String pickupLocation;
    String dropLocation;
    String status; // (REQUESTED, ACCEPTED, COMPLETED)
    Date createdAt;
}
