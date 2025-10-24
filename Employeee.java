/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeee;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.time.LocalDate;
import java.time.Period;

public class Employeee {
    String name;
    double salary;
    LocalDate hireDate;
    
    public Employeee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }
    public int getYearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Years of Service: " + getYearsOfService());
        System.out.println();
    }
    public static void main(String[] args) {
        Employeee emp1 = new Employeee("Dave", 50000, LocalDate.of(2023, 5, 10));
        Employeee emp2 = new Employeee("jobo", 60000, LocalDate.of(2024, 3, 25));
        emp1.displayInfo();
        emp2.displayInfo();
    }
}

