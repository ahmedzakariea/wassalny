package com.example.uber.service;

import com.example.uber.dto.VehicleTypeRequest;
import com.example.uber.dto.VehicleTypeResponse;
import com.example.uber.entity.VehicleType;

import java.util.List;

public interface VehicleTypeService {

    VehicleTypeResponse addVehicleType(VehicleTypeRequest request);
    List<VehicleTypeResponse> getAllVehicleTypes();

    VehicleTypeResponse getVehicleTypeById(Long id);
    VehicleTypeResponse updateVehicleType(Long id , VehicleTypeRequest request);

    void deleteVehicleType(Long id);
}
