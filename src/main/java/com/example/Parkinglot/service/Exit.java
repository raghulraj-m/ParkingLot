package com.example.Parkinglot.service;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import com.example.Parkinglot.entity.Bill;

@Service
public class Exit {

    public Bill exit(Bill bill) {
        bill.generateBill(LocalDateTime.now());
        System.out.println("Bill Generated: " + bill);
        return bill;
    }
}