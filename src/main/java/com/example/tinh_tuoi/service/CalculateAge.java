package com.example.tinh_tuoi.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class CalculateAge {

    public int ageCalculate(int year) {
        int currentYear = LocalDate.now().getYear();
        return currentYear - year;
    }
}
