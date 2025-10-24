/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employee;

/**
 *
 * @author Aubrey Rose Doromal
 */
public class Employee {
    private String name;
    private String jobTitle;
    private double salary;

    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }
    public String getName() {
        return name; 
    }
    public String getJobTitle() {
        return jobTitle;
    }
    public double getSalary() {
        return salary;
    }
    public double calculateAnnualSalary() {
        return salary * 12;
    }
    public void updateSalary(double newSalary) {
        if (newSalary >= 0) {
            this.salary = newSalary;
            System.out.println("Salary updated for " + name + " to Pesos" + newSalary);
        } else {
            System.out.println("Invalid sallary amount.");
        }
    }
    public void increaseSalary(double percentage) {
        if (percentage > 0) {
            double increase = salary * (percentage / 100);
            salary += increase;
            System.out.println("Salary incrased for " + name + " by " + percentage + "% to Pesos" + salary);
        } else {
            System.out.println("Invaalid percentage.");
        }
    }
    public static void main(String[] args) {

        Employee emp1 = new Employee("Jobo", "Virtual Assistant", 5000.00);
        Employee emp2 = new Employee("Selrahc Añora", "Video Editor", 7000.00);

        System.out.println("Employee: " + emp1.getName() + ", Job: " + emp1.getJobTitle() + ", Monthly Salary: Pesos: " + emp1.getSalary());
        System.out.println("Annual Salary: Pesos" + emp1.calculateAnnualSalary());
        System.out.println();
        System.out.println("Employee: " + emp2.getName() + ", Job: " + emp2.getJobTitle() + ", Monthly Salary: Pesos: " + emp2.getSalary());
        System.out.println("Annual Salary: Pesos" + emp2.calculateAnnualSalary());
        System.out.println();

        emp1.updateSalary(500.00);
        emp2.increaseSalary(10);
        System.out.println("\nUpdated Employee: " + emp1.getName() + ", Monthly Salary: Pesos" + emp1.getSalary());
        System.out.println("Updated Employee: " + emp2.getName() + ", Montthly Salary: Pesos" + emp2.getSalary());
    }
}
