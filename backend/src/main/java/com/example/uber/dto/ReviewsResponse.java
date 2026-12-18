package com.example.uber.dto;

public class ReviewsResponse {

    private Long id;
    private Long tripId;
    private Long passengerId;
    private Long driverId;
    private int rating;
    private String comment;

    public ReviewsResponse(Long id , Long tripId , Long passengerId,
                           Long driverId , int rating , String comment
                           ){
        this.id=id;
        this.tripId=tripId;
        this.passengerId=passengerId;
        this.driverId=driverId;
        this.rating=rating;
        this.comment=comment;
    }

    public Long getId() {
        return id;
    }

    public Long getTripId() {
        return tripId;
    }

    public Long getPassengerId() {
        return passengerId;
    }

    public Long getDriverId() {
        return driverId;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }
}
