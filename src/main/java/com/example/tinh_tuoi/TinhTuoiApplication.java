package com.example.tinh_tuoi;

import com.example.tinh_tuoi.model.Animal;
import com.example.tinh_tuoi.model.Car;
import com.example.tinh_tuoi.model.Person;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TinhTuoiApplication {

    public static void main(String[] args) {
        ApplicationContext context =
                SpringApplication.run(TinhTuoiApplication.class, args);

        Person person = context.getBean(Person.class);
        Animal animal = context.getBean(Animal.class);
        Car car = context.getBean(Car.class);

        person.displayInfo();
        animal.displayInfo();
        car.printAgeCar();
    }

}
