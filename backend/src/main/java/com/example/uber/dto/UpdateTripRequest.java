package com.example.uber.dto;

public class UpdateTripRequest {

    private Long driverId;
    private double price;

    public Long getDriverId(){
        return driverId;
    }

    public void setDriverId(Long driverId){
        this.driverId=driverId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
