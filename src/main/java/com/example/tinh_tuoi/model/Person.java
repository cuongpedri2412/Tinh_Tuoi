package com.example.tinh_tuoi.model;

import com.example.tinh_tuoi.service.CalculateAge;
import org.springframework.stereotype.Component;


@Component
public class Person {
    private String name = "Cuong";
    private int birthYear = 2004;

    private final CalculateAge age;

    public Person(CalculateAge age) {
        this.age = age;
    }

    public void displayInfo(){
        System.out.println("Tên: " + name +
                " - tuổi: " + age.ageCalculate(birthYear));
    }
}
