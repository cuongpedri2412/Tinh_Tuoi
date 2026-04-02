package com.example.tinh_tuoi.model;

import com.example.tinh_tuoi.service.CalculateAge;
import org.springframework.stereotype.Component;

@Component
public class Car {
    private String typeCar = "Toyota Camry";
    private int rollingYear = 2015;

    private final CalculateAge age;

    public Car(CalculateAge age) {
        this.age = age;
    }

    public void printAgeCar(){
        System.out.println("Tên xe: " + typeCar +
                " - tuổi đời xe: " + age.ageCalculate(rollingYear));
    }
}