package com.example.uber.repository;

import com.example.uber.entity.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewsRepository extends JpaRepository<Reviews , Long> {

    List<Reviews> findByTripId(Long tripId);
    List<Reviews>findByDriverId(Long driverId);
    List<Reviews>findByPassengerId(Long passengerId);
}
