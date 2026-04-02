package com.example.tinh_tuoi.model;

import com.example.tinh_tuoi.service.CalculateAge;
import org.springframework.stereotype.Component;


@Component
public class Animal {
    private String name = "Husky";
    private int year = 2020;

    private final CalculateAge age;

    public Animal(CalculateAge age) {
        this.age = age;
    }

    public void displayInfo(){
        System.out.println("Tên động vật: " + name +
                " - tuổi: " + age.ageCalculate(year));
    }
}