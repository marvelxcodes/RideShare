package com.marvelxcodes.rideshare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
USER	/api/v1/rides	Create Ride
USER	/api/v1/user/rides	View My Rides
DRIVER	/api/v1/driver/rides/requests	View All Pending
DRIVER	/api/v1/driver/rides/{id}/accept	Accept Ride
USER/DRIVER	/api/v1/rides/{id}/complete	Complete Ride
 */
@Controller
@RequestMapping("/api/v1")
public class RidesController {
    @PostMapping("/rides")
    void createRide() {}

    @GetMapping("/user/rides")
    void viewRides() {}

    @GetMapping("/user/driver/rides/requests")
    void viewPendingRides() {}

    @PostMapping("driver/rides/{id}/accept")
    void acceptRide() {}

    @PostMapping("driver/rides/{id}/complete")
    void completeRide() {}
}
