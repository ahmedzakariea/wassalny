package com.example.uber.service;

import com.example.uber.dto.AddVehicleRequest;
import com.example.uber.dto.VehicleResponse;
import java.util.List;
public interface VehicleService {

    VehicleResponse addVehicle(AddVehicleRequest request);
    VehicleResponse getVehicleById(Long id);

    List<VehicleResponse> getVehiclesByDriverId(Long driverId);
}
