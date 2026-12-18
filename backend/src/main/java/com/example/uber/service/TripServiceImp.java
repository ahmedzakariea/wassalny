
package com.example.uber.service;

import com.example.uber.dto.AddTripRequest;
import com.example.uber.dto.TripResponse;
import com.example.uber.dto.UpdateTripRequest;
import com.example.uber.entity.Trip;
import com.example.uber.entity.DeclinedTrip;
import com.example.uber.enums.TripStatus;
import com.example.uber.repository.TripRepository;
import com.example.uber.repository.DeclinedTripRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripServiceImp implements TripService {

    private final TripRepository tripRepository;
    private final DeclinedTripRepository declinedTripRepository;

    public TripServiceImp(
            TripRepository tripRepository,
            DeclinedTripRepository declinedTripRepository) {
        this.tripRepository = tripRepository;
        this.declinedTripRepository = declinedTripRepository;
    }

    @Override
    public TripResponse addTrip(AddTripRequest request) {

        Trip trip = new Trip();

        trip.setPassengerId(request.getPassengerId());
        trip.setPickupLocation(request.getPickupLocation());
        trip.setDestination(request.getDestination());
        trip.setPrice(0);
        trip.setStatus(TripStatus.REQUESTED);

        return mapToResponse(tripRepository.save(trip));
    }

    @Override
    public TripResponse getTripById(Long id) {

        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        return mapToResponse(trip);
    }

    @Override
    public List<TripResponse> getAllTrips() {

        return tripRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<TripResponse> getTripsByPassengerId(Long passengerId) {

        return tripRepository.findByPassengerId(passengerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<TripResponse> getTripsByDriverId(Long driverId) {

        return tripRepository.findByDriverId(driverId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<TripResponse> getAvailableTrips(Long driverId) {

        List<Long> declinedIds = declinedTripRepository
                .findByDriverId(driverId)
                .stream()
                .map(DeclinedTrip::getTripId)
                .toList();

        return tripRepository
                .findByStatusAndDriverIdIsNull(TripStatus.REQUESTED)
                .stream()
                .filter(trip -> !declinedIds.contains(trip.getId()))
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public TripResponse acceptTrip(Long id, UpdateTripRequest request) {

        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        if (trip.getStatus() != TripStatus.REQUESTED
                || trip.getDriverId() != null) {
            throw new RuntimeException("Trip is no longer available");
        }

        trip.setDriverId(request.getDriverId());
        trip.setPrice(request.getPrice());
        trip.setStatus(TripStatus.ACCEPTED);

        return mapToResponse(tripRepository.save(trip));
    }

    @Override
    public TripResponse updateTripStatus(Long id, TripStatus status) {

        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        trip.setStatus(status);

        return mapToResponse(tripRepository.save(trip));
    }

    @Override
    public void declineTrip(Long tripId, Long driverId) {

        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        if (trip.getStatus() != TripStatus.REQUESTED
                || trip.getDriverId() != null) {
            throw new RuntimeException("Trip is no longer available");
        }

        if (!declinedTripRepository.existsByTripIdAndDriverId(
                tripId, driverId)) {

            declinedTripRepository.save(
                    new DeclinedTrip(tripId, driverId)
            );
        }
    }

    @Override
    public void deleteTrip(Long id) {

        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        tripRepository.delete(trip);
    }

    private TripResponse mapToResponse(Trip trip) {

        return new TripResponse(
                trip.getId(),
                trip.getPassengerId(),
                trip.getDriverId(),
                trip.getPickupLocation(),
                trip.getDestination(),
                trip.getPrice(),
                trip.getStatus()
        );
    }
}
