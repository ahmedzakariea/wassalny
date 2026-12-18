
package com.example.uber.controller;

import com.example.uber.dto.AddReviewRequest;
import com.example.uber.dto.ReviewsResponse;
import com.example.uber.service.ReviewsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "http://localhost:4200")
public class ReviewsController {

    private final ReviewsService reviewsService;

    public ReviewsController(ReviewsService reviewsService) {
        this.reviewsService = reviewsService;
    }

    @PostMapping
    public ReviewsResponse addReview(@RequestBody AddReviewRequest request) {
        return reviewsService.addReview(request);
    }

    @GetMapping
    public List<ReviewsResponse> getAllReviews() {
        return reviewsService.getAllReviews();
    }

    @GetMapping("/{id}")
    public ReviewsResponse getReviewById(@PathVariable Long id) {
        return reviewsService.getReviewById(id);
    }

    @GetMapping("/trip/{tripId}")
    public List<ReviewsResponse> getReviewsByTripId(@PathVariable Long tripId) {
        return reviewsService.getReviewsByTripId(tripId);
    }

    @GetMapping("/driver/{driverId}")
    public List<ReviewsResponse> getReviewsByDriverId(@PathVariable Long driverId) {
        return reviewsService.getReviewsByDriverId(driverId);
    }

    @GetMapping("/passenger/{passengerId}")
    public List<ReviewsResponse> getReviewsByPassengerId(@PathVariable Long passengerId) {
        return reviewsService.getReviewsByPassengerId(passengerId);
    }

    @DeleteMapping("/{id}")
    public void deleteReview(@PathVariable Long id) {
        reviewsService.deleteReview(id);
    }
}
