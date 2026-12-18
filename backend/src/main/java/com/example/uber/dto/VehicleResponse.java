package com.example.uber.dto;

public class VehicleResponse {
    private Long id;
    private Long driverId;
    private String plateNumber;
    private Long vehicleTypeId;

    public VehicleResponse(Long id , Long driverId , String plateNumber , Long vehicleTypeId){
        this.id=id;
        this.driverId=driverId;
        this.plateNumber=plateNumber;
        this.vehicleTypeId=vehicleTypeId;
    }

    public Long getId() {
        return id;
    }

    public Long getDriverId() {
        return driverId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public Long getVehicleTypeId() {
        return vehicleTypeId;
    }
}
