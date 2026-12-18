
package com.example.uber.controller;

import com.example.uber.dto.AddTripRequest;
import com.example.uber.dto.TripResponse;
import com.example.uber.dto.UpdateTripRequest;
import com.example.uber.dto.UpdateTripStatusRequest;
import com.example.uber.service.TripService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/trips")
@CrossOrigin(origins = "http://localhost:4200")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @PostMapping
    public TripResponse addTrip(@RequestBody AddTripRequest request) {
        return tripService.addTrip(request);
    }

    @GetMapping
    public List<TripResponse> getAllTrips() {
        return tripService.getAllTrips();
    }

    @GetMapping("/{id}")
    public TripResponse getTripById(@PathVariable Long id) {
        return tripService.getTripById(id);
    }

    @GetMapping("/passenger/{passengerId}")
    public List<TripResponse> getTripByPassengerId(
            @PathVariable Long passengerId) {
        return tripService.getTripsByPassengerId(passengerId);
    }

    @GetMapping("/driver/{driverId}")
    public List<TripResponse> getTripsByDriverId(
            @PathVariable Long driverId) {
        return tripService.getTripsByDriverId(driverId);
    }

    @GetMapping("/available/{driverId}")
    public List<TripResponse> getAvailableTrips(
            @PathVariable Long driverId) {
        return tripService.getAvailableTrips(driverId);
    }

    @PutMapping("/{id}/accept")
    public TripResponse acceptTrip(
            @PathVariable Long id,
            @RequestBody UpdateTripRequest request) {
        return tripService.acceptTrip(id, request);
    }

    @PutMapping("/{id}/status")
    public TripResponse updateTripStatus(
            @PathVariable Long id,
            @RequestBody UpdateTripStatusRequest request) {
        return tripService.updateTripStatus(id, request.getStatus());
    }

    @PutMapping("/{id}/decline/{driverId}")
    public void declineTrip(
            @PathVariable Long id,
            @PathVariable Long driverId) {
        tripService.declineTrip(id, driverId);
    }

    @DeleteMapping("/{id}")
    public void deleteTrip(@PathVariable Long id) {
        tripService.deleteTrip(id);
    }
}
