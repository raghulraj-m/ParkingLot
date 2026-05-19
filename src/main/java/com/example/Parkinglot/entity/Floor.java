package com.example.Parkinglot.entity;

import java.util.ArrayList;

public class Floor {
    private static final int MAX_CARS = 5;
    private static final int MAX_BIKES = 10;
    private static final int MAX_TRUCKS = 2;

    private ArrayList<Car> cars = new ArrayList<>();
    private ArrayList<Bike> bikes = new ArrayList<>();
    private ArrayList<Truck> trucks = new ArrayList<>();

    public boolean addVehicle(Vehicle vehicle) {
        if (vehicle instanceof Car && cars.size() < MAX_CARS) {
            cars.add((Car) vehicle); return true;
        } else if (vehicle instanceof Bike && bikes.size() < MAX_BIKES) {
            bikes.add((Bike) vehicle); return true;
        } else if (vehicle instanceof Truck && trucks.size() < MAX_TRUCKS) {
            trucks.add((Truck) vehicle); return true;
        }
        return false; // Floor full for this vehicle type
    }

    public boolean removeVehicle(String vehicleNum) {
        return cars.removeIf(v -> v.getVehicleNum().equals(vehicleNum))
            || bikes.removeIf(v -> v.getVehicleNum().equals(vehicleNum))
            || trucks.removeIf(v -> v.getVehicleNum().equals(vehicleNum));
    }

    public int availableCarSpots()   { return MAX_CARS - cars.size(); }
    public int availableBikeSpots()  { return MAX_BIKES - bikes.size(); }
    public int availableTruckSpots() { return MAX_TRUCKS - trucks.size(); }
}