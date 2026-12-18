package com.example.uber.dto;

public class AddTripRequest {

    private Long passengerId;
    private String pickupLocation;
    private String destination;

    public Long getPassengerId(){
        return passengerId;
    }

    public void setPassengerId(Long passengerId){
        this.passengerId=passengerId;
    }

    public String getPickupLocation(){
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation){
        this.pickupLocation=pickupLocation;
    }

    public String getDestination(){
        return destination;
    }

    public void setDestination(String destination){
        this.destination=destination;
    }
}
