package com.example.uber.entity;


import jakarta.persistence.*;

@Entity
@Table(name="vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "driver_id" , nullable = false)
    private Long driverId;

    @Column(name="plate_number" , nullable =false , unique = true)
    private String plateNumber;

    @Column(name="vehicle_type_id" , nullable = false)
    private Long vehicleTypeId;

    public Vehicle(){

    }

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id=id;
    }

    public Long getDriverId(){
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public void setVehicleTypeId(Long vehicleTypeId) {
        this.vehicleTypeId = vehicleTypeId;
    }

    public Long getVehicleTypeId() {
        return vehicleTypeId;
    }
}
