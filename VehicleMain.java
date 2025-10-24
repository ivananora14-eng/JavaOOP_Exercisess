/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vehiclemain;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

class Vehicle {
    String make, model;
    int year;

    Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }
    void displayDetails() {
        System.out.println(year + "" + make + ""+ model);
    }
}
class Car extends Vehicle {
    double trunkSize;
    Car(String make, String model, int year, double trunkSize) {
        super(make, model, year);
        this.trunkSize = trunkSize;
    }
    void displayDetails() {
        super.displayDetails();
        System.out.println("Trunk Size: " + trunkSize + " cubic feet");
    }
}
class Truck extends Vehicle {
    double payloadCapacity;
    Truck(String make, String model, int year, double payloadCapacity) {
        super(make, model, year);
        this.payloadCapacity = payloadCapacity;
    }
    void displayDetails() {
        super.displayDetails();
        System.out.println("Payload Capacity: " + payloadCapacity + " tons");
    }
}
public class VehicleMain {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Conquest", 2022, 15.1);
        Truck truck = new Truck("Ford", "F-150", 2021, 1.5);
        System.out.println("Car Details:");
        car.displayDetails();
        System.out.println("\nTruck Details:");
        truck.displayDetails();
    }
}

