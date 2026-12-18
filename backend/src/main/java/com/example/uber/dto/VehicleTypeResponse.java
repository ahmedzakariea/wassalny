package com.example.uber.dto;

public class VehicleTypeResponse {
    private Long id;
    private String typeName;

    public VehicleTypeResponse(Long id,String typeName){
        this.id=id;
        this.typeName=typeName;
    }

    public Long getId(){
        return id;
    }

    public String getTypeName() {
        return typeName;
    }
}
