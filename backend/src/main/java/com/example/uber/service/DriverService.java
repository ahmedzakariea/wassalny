package com.example.uber.service;

import com.example.uber.dto.DriverResponse;
import com.example.uber.dto.UpdateAvailabilityRequest;


public interface DriverService {

    DriverResponse getDriverById(Long id);
    DriverResponse getDriverByUserId(Long userId);
    DriverResponse updateAvailability(Long id , UpdateAvailabilityRequest request);
}
