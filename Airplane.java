/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.airplane;

/**
 *
 * @author Aubrey Rose Doromal
 */
public class Airplane {
    String flightNumber, destination, departureTime;
    boolean delayed;
    
    Airplane(String fn, String d, String dt) {
        flightNumber = fn; destination = d; departureTime = dt;
    }
    public void delay() { delayed = true; }
    public void status() {
        System.out.println(flightNumber+ " to "+ destination+ " at "+ departureTime +
            (delayed ? " - Delayed" : " - On Time"));
    }
    public static void main(String[] args) {
        Airplane ap = new Airplane("FL13", "CEBU", "10:30 AM");
        ap.status();
        ap.delay();
    }
}
