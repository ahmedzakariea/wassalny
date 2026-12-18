package com.example.uber.controller;


import com.example.uber.dto.DriverResponse;
import com.example.uber.dto.UpdateAvailabilityRequest;
import com.example.uber.entity.Driver;
import com.example.uber.service.DriverService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
@RestController
@RequestMapping("/api/drivers")
@CrossOrigin(origins = "http://localhost:4200")
public class DriverController {
    private final DriverService driverService;

    public DriverController(DriverService driverService){
        this.driverService=driverService;
    }

    @GetMapping("/{id}")
    public DriverResponse getDriverById(@PathVariable Long id){
        return driverService.getDriverById(id);
    }

    @GetMapping("/user/{userId}")
    public DriverResponse getDriverByUserId(@PathVariable Long userId){
        return driverService.getDriverByUserId(userId);
    }

    @PutMapping("/{id}/availability")
    public DriverResponse updateAvailability(
            @PathVariable Long id,
            @RequestBody UpdateAvailabilityRequest request
            ){
        return driverService.updateAvailability(id , request);
    }
}
