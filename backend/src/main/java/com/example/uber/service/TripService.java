
package com.example.uber.service;

import com.example.uber.dto.AddTripRequest;
import com.example.uber.dto.TripResponse;
import com.example.uber.dto.UpdateTripRequest;
import com.example.uber.enums.TripStatus;

import java.util.List;

public interface TripService {

    TripResponse addTrip(AddTripRequest request);

    TripResponse getTripById(Long id);

    List<TripResponse> getAllTrips();

    List<TripResponse> getTripsByPassengerId(Long passengerId);

    List<TripResponse> getTripsByDriverId(Long driverId);

    List<TripResponse> getAvailableTrips(Long driverId);

    TripResponse acceptTrip(Long id, UpdateTripRequest request);

    TripResponse updateTripStatus(Long id, TripStatus status);

    void declineTrip(Long tripId, Long driverId);

    void deleteTrip(Long id);
}
