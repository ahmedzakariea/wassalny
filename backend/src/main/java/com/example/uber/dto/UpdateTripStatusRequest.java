package com.example.uber.dto;

import com.example.uber.enums.TripStatus;

public class UpdateTripStatusRequest {

    private TripStatus status;

    public TripStatus getStatus() {
        return status;
    }

    public void setStatus(TripStatus status) {
        this.status = status;
    }
}