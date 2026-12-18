package com.example.uber.dto;

public class DriverResponse {
    private Long id;
    private Long userId;
    private boolean available;

    public DriverResponse(Long id , Long userId , boolean available){
        this.id=id;
        this.userId=userId;
        this.available=available;
    }

    public Long getId() {
        return id;
    }


    public Long getUserId() {
        return userId;
    }


    public boolean isAvailable() {
        return available;
    }

}
