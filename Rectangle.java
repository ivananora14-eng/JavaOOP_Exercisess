/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rectangle;

/**
 *
 * @author Aubrey Rose Doromal
 */
public class Rectangle {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
public double calculateArea() {
        return width * height;
    }
public double calculatePerimeter() {
        return 2 * (width + height);
    }
public static void main(String[] args) {
        Rectangle rect = new Rectangle(5.0, 3.5);

        System.out.println("area rectangle: " + rect.calculateArea());
        System.out.println("perimeter rectangle: " + rect.calculatePerimeter());
    }
}
