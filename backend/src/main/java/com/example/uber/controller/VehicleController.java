package com.example.uber.controller;
import com.example.uber.dto.AddVehicleRequest;
import com.example.uber.dto.VehicleResponse;
import com.example.uber.service.VehicleService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "http://localhost:4200")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public VehicleResponse addVehicle(@RequestBody AddVehicleRequest request){
        return  vehicleService.addVehicle(request);
    }

    @GetMapping("/{id}")
    public VehicleResponse getVehicleById(@PathVariable Long id){
        return vehicleService.getVehicleById(id);
    }

    @GetMapping("/driver/{driverId}")
    public List<VehicleResponse> getVehiclesByDriverId(@PathVariable Long driverId){
        return vehicleService.getVehiclesByDriverId(driverId);
    }
}
