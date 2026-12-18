
package com.example.uber.repository;

import com.example.uber.entity.Trip;
import com.example.uber.enums.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByPassengerId(Long passengerId);

    List<Trip> findByDriverId(Long driverId);

    List<Trip> findByStatusAndDriverIdIsNull(TripStatus status);
}
