package com.example.Parkinglot.entity;

import java.time.LocalDateTime;
import java.time.Duration;

public class Bill {

    private static int billIdCounter = 1;

    private int id;
    private String vehicleType;
    private String vehicleNum;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double amount;

    // Called when vehicle ENTERS
    public Bill(String vehicleType, String vehicleNum, LocalDateTime entryTime) {
        this.id = billIdCounter++;
        this.vehicleType = vehicleType;
        this.vehicleNum = vehicleNum;
        this.entryTime = entryTime;
        this.exitTime = null;
        this.amount = 0.0;
    }

    // Called when vehicle EXITS — calculates charges
    public void generateBill(LocalDateTime exitTime) {
        this.exitTime = exitTime;
        this.amount = calculateAmount();
    }

    private double calculateAmount() {
        long hours = Duration.between(entryTime, exitTime).toHours();
        if (hours == 0) hours = 1; // Minimum 1 hour charge

        switch (vehicleType.toLowerCase()) {
            case "bike":  return hours * 10.0;
            case "car":   return hours * 20.0;
            case "truck": return hours * 40.0;
            default:      return hours * 20.0;
        }
    }

    // Getters
    public int getId()                    { return id; }
    public String getVehicleType()        { return vehicleType; }
    public String getVehicleNum()         { return vehicleNum; }
    public LocalDateTime getEntryTime()   { return entryTime; }
    public LocalDateTime getExitTime()    { return exitTime; }
    public double getAmount()             { return amount; }

    @Override
    public String toString() {
        return "Bill{" +
                "id=" + id +
                ", vehicleType='" + vehicleType + '\'' +
                ", vehicleNum='" + vehicleNum + '\'' +
                ", entryTime=" + entryTime +
                ", exitTime=" + exitTime +
                ", amount=Rs." + amount +
                '}';
    }
}