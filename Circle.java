/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.circle;

/**
 *
 * @author Aubrey Rose Doromal
 */
public class Circle {
    private double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
public double getRadius() {
        return radius;
    }
public void setRadius(double radius) {
        this.radius = radius;
    }
public double calculateArea() {
        return Math.PI * radius * radius;
    }
public double calculateCircumference() {
        return 2 * Math.PI * radius;
    }
public static void main(String[] args) {
        Circle circle = new Circle(4.5);

        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.calculateArea());
        System.out.println("Circumference: " + circle.calculateCircumference());
        circle.setRadius(7.0);
        
        System.out.println("Calculate update Radius: " + circle.getRadius());
        System.out.println("Calculate update Area: " + circle.calculateArea());
        System.out.println("Calculate update Circumference: " + circle.calculateCircumference());
    }
}

