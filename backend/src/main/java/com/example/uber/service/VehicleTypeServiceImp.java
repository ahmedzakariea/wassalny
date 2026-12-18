package com.example.uber.service;
import com.example.uber.dto.VehicleTypeRequest;
import com.example.uber.dto.VehicleTypeResponse;
import com.example.uber.entity.VehicleType;
import com.example.uber.repository.VehicleTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleTypeServiceImp implements VehicleTypeService {
    private final VehicleTypeRepository vehicleTypeRepository;

    public VehicleTypeServiceImp(VehicleTypeRepository vehicleTypeRepository){
        this.vehicleTypeRepository=vehicleTypeRepository;
    }

    @Override
    public VehicleTypeResponse addVehicleType(VehicleTypeRequest request){
        VehicleType vehicleType=new VehicleType();
        vehicleType.setTypeName(request.getTypeName());

        VehicleType savedType = vehicleTypeRepository.save(vehicleType);

        return new VehicleTypeResponse(
                savedType.getId(),
                savedType.getTypeName()
        );
    }

    @Override
    public List<VehicleTypeResponse> getAllVehicleTypes(){
        List<VehicleType> types=vehicleTypeRepository.findAll();

        return types.stream().map(type -> new VehicleTypeResponse(
                type.getId(),
                type.getTypeName()
        )).toList();
    }

    @Override
    public VehicleTypeResponse getVehicleTypeById(Long id){
        VehicleType type =vehicleTypeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Vehicle Not Found"));

        return new VehicleTypeResponse(
                type.getId(),
                type.getTypeName()
        );
    }

    @Override
    public VehicleTypeResponse updateVehicleType(Long id , VehicleTypeRequest request){
        VehicleType type = vehicleTypeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("vehicle type not found"));

        type.setTypeName(request.getTypeName());

        VehicleType updatedType=vehicleTypeRepository.save(type);

        return new VehicleTypeResponse(
                updatedType.getId(),
                updatedType.getTypeName()
        );
    }
    @Override
    public void deleteVehicleType(Long id) {

        VehicleType type = vehicleTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle type not found"));

        vehicleTypeRepository.delete(type);
    }
}
