
package com.example.uber.service;

import com.example.uber.dto.AddReviewRequest;
import com.example.uber.dto.ReviewsResponse;
import com.example.uber.entity.Reviews;
import com.example.uber.repository.ReviewsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewsServiceImp implements ReviewsService {

    private final ReviewsRepository reviewsRepository;

    public ReviewsServiceImp(ReviewsRepository reviewsRepository) {
        this.reviewsRepository = reviewsRepository;
    }

    @Override
    public ReviewsResponse addReview(AddReviewRequest request) {

        Reviews review = new Reviews();

        review.setTripId(request.getTripId());
        review.setPassengerId(request.getPassengerId());
        review.setDriverId(request.getDriverId());
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        Reviews savedReview = reviewsRepository.save(review);

        return mapToResponse(savedReview);
    }

    @Override
    public ReviewsResponse getReviewById(Long id) {

        Reviews review = reviewsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        return mapToResponse(review);
    }

    @Override
    public List<ReviewsResponse> getAllReviews() {

        List<Reviews> reviews = reviewsRepository.findAll();

        return reviews.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ReviewsResponse> getReviewsByTripId(Long tripId) {

        List<Reviews> reviews = reviewsRepository.findByTripId(tripId);

        return reviews.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ReviewsResponse> getReviewsByDriverId(Long driverId) {

        List<Reviews> reviews = reviewsRepository.findByDriverId(driverId);

        return reviews.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ReviewsResponse> getReviewsByPassengerId(Long passengerId) {

        List<Reviews> reviews = reviewsRepository.findByPassengerId(passengerId);

        return reviews.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void deleteReview(Long id) {

        Reviews review = reviewsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        reviewsRepository.delete(review);
    }

    private ReviewsResponse mapToResponse(Reviews review) {

        return new ReviewsResponse(
                review.getId(),
                review.getTripId(),
                review.getPassengerId(),
                review.getDriverId(),
                review.getRating(),
                review.getComment()
        );
    }
}
