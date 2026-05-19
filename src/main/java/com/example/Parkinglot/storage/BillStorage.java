package com.example.Parkinglot.storage;

import org.springframework.stereotype.Component;
import com.example.Parkinglot.entity.Bill;
import java.util.HashMap;
import java.util.Map;

@Component
public class BillStorage {

    private Map<String, Bill> activeBills = new HashMap<>();

    public void saveBill(String vehicleNum, Bill bill) {
        activeBills.put(vehicleNum, bill);
    }

    public Bill getBill(String vehicleNum) {
        return activeBills.get(vehicleNum);
    }

    public void removeBill(String vehicleNum) {
        activeBills.remove(vehicleNum);
    }

    public boolean exists(String vehicleNum) {
        return activeBills.containsKey(vehicleNum);
    }
}