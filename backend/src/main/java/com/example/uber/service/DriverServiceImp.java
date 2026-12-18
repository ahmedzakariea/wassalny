
package com.example.uber.service;

import com.example.uber.dto.DriverResponse;
import com.example.uber.dto.UpdateAvailabilityRequest;
import com.example.uber.entity.Driver;
import com.example.uber.repository.DriverRepository;
import org.springframework.stereotype.Service;

@Service
public class DriverServiceImp implements DriverService {

    private final DriverRepository driverRepository;

    public DriverServiceImp(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    @Override
    public DriverResponse getDriverById(Long id) {

        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        return new DriverResponse(
                driver.getId(),
                driver.getUserId(),
                driver.isAvailable()
        );
    }

    @Override
    public DriverResponse getDriverByUserId(Long userId) {

        Driver driver = driverRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        return new DriverResponse(
                driver.getId(),
                driver.getUserId(),
                driver.isAvailable()
        );
    }

    @Override
    public DriverResponse updateAvailability(Long id, UpdateAvailabilityRequest request) {

        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        driver.setAvailable(request.isAvailable());

        driverRepository.save(driver);

        return new DriverResponse(
                driver.getId(),
                driver.getUserId(),
                driver.isAvailable()
        );
    }
}
