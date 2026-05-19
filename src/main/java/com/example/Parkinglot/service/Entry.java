package com.example.Parkinglot.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.Parkinglot.entity.Bill;
import com.example.Parkinglot.entity.Vehicle;

@Service
public class Entry {

    public Bill enter(Vehicle vehicle, String vehicleType, String vehicleNum) {
        vehicle.enterVehicle(vehicleType, vehicleNum);
        return new Bill(vehicle.getVehicleType(), vehicle.getVehicleNum(), LocalDateTime.now());
    }
}
