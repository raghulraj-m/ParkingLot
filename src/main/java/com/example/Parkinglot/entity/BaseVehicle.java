package com.example.Parkinglot.entity;

public abstract class BaseVehicle implements Vehicle {
    protected String vehicleType;
    protected String vehicleNum;

    @Override
    public void enterVehicle(String vehicleType, String vehicleNum) {
        this.vehicleType = vehicleType;
        this.vehicleNum = vehicleNum;
    }

    @Override
    public String getVehicleType() { return this.vehicleType; }

    @Override
    public String getVehicleNum() { return this.vehicleNum; }
}