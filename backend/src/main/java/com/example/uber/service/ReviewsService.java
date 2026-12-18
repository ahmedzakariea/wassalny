package com.example.uber.service;
import com.example.uber.dto.AddReviewRequest;
import com.example.uber.dto.ReviewsResponse;

import java.util.List;
public interface ReviewsService {

    ReviewsResponse addReview(AddReviewRequest reviewRequest);

    ReviewsResponse getReviewById(Long id);

    List<ReviewsResponse>getAllReviews();
    List<ReviewsResponse>getReviewsByTripId(Long tripId);
    List <ReviewsResponse>getReviewsByDriverId(Long driverId);
    List <ReviewsResponse>getReviewsByPassengerId(Long passengerId);

    void deleteReview(Long id);
}
