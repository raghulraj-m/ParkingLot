package com.example.Parkinglot.entity;

public interface Vehicle {
    String getVehicleType();
    String getVehicleNum();
    void enterVehicle(String vehicleType, String vehicleNum);
}