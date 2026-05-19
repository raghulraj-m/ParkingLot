package com.example.Parkinglot.entity;

import java.util.ArrayList;

public class ParkingLot {
    private ArrayList<Floor> floors = new ArrayList<>();

    public void addFloor(Floor floor) {
        floors.add(floor);
    }

    public Floor getAvailableFloor(Vehicle vehicle) {
        for (Floor floor : floors) {
            if (vehicle instanceof Car && floor.availableCarSpots() > 0) return floor;
            if (vehicle instanceof Bike && floor.availableBikeSpots() > 0) return floor;
            if (vehicle instanceof Truck && floor.availableTruckSpots() > 0) return floor;
        }
        return null; // No space available
    }

    public boolean parkVehicle(Vehicle vehicle) {
        Floor floor = getAvailableFloor(vehicle);
        if (floor != null) return floor.addVehicle(vehicle);
        return false;
    }
}