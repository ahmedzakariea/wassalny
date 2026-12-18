
package com.example.uber.service;

import com.example.uber.dto.AddVehicleRequest;
import com.example.uber.dto.VehicleResponse;
import com.example.uber.entity.Vehicle;
import com.example.uber.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleServiceImp implements VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleServiceImp(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public VehicleResponse addVehicle(AddVehicleRequest request) {

        Vehicle vehicle = new Vehicle();

        vehicle.setDriverId(request.getDriverId());
        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setVehicleTypeId(request.getVehicleTypeId());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return new VehicleResponse(
                savedVehicle.getId(),
                savedVehicle.getDriverId(),
                savedVehicle.getPlateNumber(),
                savedVehicle.getVehicleTypeId()
        );
    }

    @Override
    public VehicleResponse getVehicleById(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getDriverId(),
                vehicle.getPlateNumber(),
                vehicle.getVehicleTypeId()
        );
    }

    @Override
    public List<VehicleResponse> getVehiclesByDriverId(Long driverId) {

        List<Vehicle> vehicles = vehicleRepository.findByDriverId(driverId);

        return vehicles.stream()
                .map(vehicle -> new VehicleResponse(
                        vehicle.getId(),
                        vehicle.getDriverId(),
                        vehicle.getPlateNumber(),
                        vehicle.getVehicleTypeId()
                ))
                .toList();
    }
}
