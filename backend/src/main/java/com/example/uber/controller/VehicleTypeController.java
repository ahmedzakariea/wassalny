package com.example.uber.controller;

import com.example.uber.dto.VehicleTypeRequest;
import com.example.uber.dto.VehicleTypeResponse;
import com.example.uber.entity.Vehicle;
import com.example.uber.service.VehicleTypeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
@RestController
@RequestMapping("/api/vehicle-types")
@CrossOrigin(origins = "http://localhost:4200")
public class VehicleTypeController {
    private final VehicleTypeService vehicleTypeService;

    public VehicleTypeController(VehicleTypeService vehicleTypeService){
        this.vehicleTypeService=vehicleTypeService;
    }

    @PostMapping
    public VehicleTypeResponse addVehicleType(@RequestBody VehicleTypeRequest request){
        return vehicleTypeService.addVehicleType(request);
    }

    @GetMapping
    public List <VehicleTypeResponse> getAllVehicleTypes(){
        return vehicleTypeService.getAllVehicleTypes();
    }

    @GetMapping("/{id}")
    public VehicleTypeResponse getVehicleTypeById(@PathVariable Long id){
        return vehicleTypeService.getVehicleTypeById(id);
    }

    @PutMapping("/{id}")
    public VehicleTypeResponse updateVehicleType(
            @PathVariable Long id,
            @RequestBody VehicleTypeRequest request
    ){
        return vehicleTypeService.updateVehicleType(id ,request);
    }

    @DeleteMapping("/{id}")
    public String deleteVehicleType(@PathVariable Long id) {
        vehicleTypeService.deleteVehicleType(id);
        return "Vehicle type deleted successfully";
    }
}
