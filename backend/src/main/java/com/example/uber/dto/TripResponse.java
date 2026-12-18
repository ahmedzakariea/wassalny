package com.example.uber.dto;

import com.example.uber.enums.TripStatus;

public class TripResponse {

    private Long id;
    private Long passengerId;
    private Long driverId;
    private String pickupLocation;
    private String destination;
    private double price;
    private TripStatus status;

    public TripResponse(Long id , Long passengerId , Long driverId,
                        String pickupLocation , String destination,
                        double price , TripStatus status){
        this.id=id;
        this.passengerId=passengerId;
        this.driverId=driverId;
        this.pickupLocation=pickupLocation;
        this.destination=destination;
        this.price=price;
        this.status=status;
    }

    public Long getId() {
        return id;
    }

    public Long getPassengerId() {
        return passengerId;
    }

    public Long getDriverId() {
        return driverId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public double getPrice() {
        return price;
    }

    public TripStatus getStatus() {
        return status;
    }

    public String getDestination() {
        return destination;
    }
}
