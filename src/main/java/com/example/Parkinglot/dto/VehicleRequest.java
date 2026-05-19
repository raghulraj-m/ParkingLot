package com.example.Parkinglot.dto;

public class VehicleRequest {
    private String vehicleType;  // "car", "bike", "truck"
    private String vehicleNum;

    // Getters and Setters
    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public String getVehicleNum() { return vehicleNum; }
    public void setVehicleNum(String vehicleNum) { this.vehicleNum = vehicleNum; }
}