package com.marvelxcodes.rideshare.model;

import java.util.Date;

public class RideModel {
    String id;
    String userId;
    String driverId = null;
    String pickupLocation;
    String dropLocation;
    String status; // (REQUESTED, ACCEPTED, COMPLETED)
    Date createdAt;
}
