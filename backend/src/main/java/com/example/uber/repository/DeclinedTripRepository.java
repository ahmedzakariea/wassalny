
package com.example.uber.repository;

import com.example.uber.entity.DeclinedTrip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DeclinedTripRepository
        extends JpaRepository<DeclinedTrip, Long> {

    boolean existsByTripIdAndDriverId(Long tripId, Long driverId);

    List<DeclinedTrip> findByDriverId(Long driverId);
}
