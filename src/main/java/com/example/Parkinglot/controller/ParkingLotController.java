package com.example.Parkinglot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Parkinglot.dto.VehicleRequest;
import com.example.Parkinglot.entity.*;
import com.example.Parkinglot.service.Entry;
import com.example.Parkinglot.service.Exit;
import com.example.Parkinglot.storage.BillStorage;

@RestController
@RequestMapping("/parking")
public class ParkingLotController {

    @Autowired
    private Entry entryService;

    @Autowired
    private Exit exitService;

    @Autowired
    private BillStorage billStorage;

    // ✅ ENTER API
    @PostMapping("/enter")
    public ResponseEntity<?> enterVehicle(@RequestBody VehicleRequest request) {

        // Check if vehicle already parked
        if (billStorage.exists(request.getVehicleNum())) {
            return ResponseEntity.badRequest()
                .body("Vehicle " + request.getVehicleNum() + " is already parked!");
        }

        // Create correct vehicle type
        Vehicle vehicle;
        switch (request.getVehicleType().toLowerCase()) {
            case "car":   vehicle = new Car();   break;
            case "bike":  vehicle = new Bike();  break;
            case "truck": vehicle = new Truck(); break;
            default:
                return ResponseEntity.badRequest()
                    .body("Invalid vehicle type! Use: car, bike, truck");
        }

        // Generate entry bill
        Bill bill = entryService.enter(vehicle, request.getVehicleType(), request.getVehicleNum());
        billStorage.saveBill(request.getVehicleNum(), bill);

        return ResponseEntity.ok(bill);
    }

    // ✅ EXIT API
    @PostMapping("/exit/{vehicleNum}")
    public ResponseEntity<?> exitVehicle(@PathVariable String vehicleNum) {

        // Check if vehicle exists
        if (!billStorage.exists(vehicleNum)) {
            return ResponseEntity.badRequest()
                .body("Vehicle " + vehicleNum + " not found in parking!");
        }

        // Get bill and finalize it
        Bill bill = billStorage.getBill(vehicleNum);
        Bill finalBill = exitService.exit(bill);
        billStorage.removeBill(vehicleNum);

        return ResponseEntity.ok(finalBill);
    }

    // ✅ CHECK STATUS API
    @GetMapping("/status/{vehicleNum}")
    public ResponseEntity<?> checkStatus(@PathVariable String vehicleNum) {
        if (!billStorage.exists(vehicleNum)) {
            return ResponseEntity.badRequest()
                .body("Vehicle " + vehicleNum + " not found in parking!");
        }
        return ResponseEntity.ok(billStorage.getBill(vehicleNum));
    }
}