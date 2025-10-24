/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.flightandhotel;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

class Flightandhotel {
    List<String> flights  = new ArrayList<>();
    List<String> hotels = new ArrayList<>();
    List<String> reservations = new ArrayList<>();
    
    Flightandhotel() {
        flights.add("Flight 101 - Davao to Cebu");
        flights.add("Flight 202 - Cebu to Davao");
        hotels.add("Waterfront Hotel");
        hotels.add("Bai Hotel");
    }
    public void searchFlights() {
        System.out.println("Available Flights:");
        for (String f : flights) System.out.println("- " + f);
    }
    public void searchHotels() {
        System.out.println("Available Hotels:");
        for (String h : hotels) System.out.println("- " + h);
    }
    public void book(String name) {
        reservations.add(name);
        System.out.println("" +name + " has been booked!");
    }
    public void cancel(String name) {
        if (reservations.remove(name))
            System.out.println("" +name + " has been canceled.");
        else
            System.out.println("no reservation for"+ name);
    }
    public void showReservations() {
        System.out.println("\nCurrent Reservations:");
        if (reservations.isEmpty())
            System.out.println("No bookings.");
        else
            for (String r : reservations) System.out.println("-"+ r);
    }
    public static void main(String[] args) {
        Flightandhotel tb = new Flightandhotel();
        tb.searchFlights();
        tb.searchHotels();
        tb.book("Flight 101 - Manila to Cebu");
        tb.book("Waterfront Hotel");
        tb.showReservations();
        tb.cancel("Bai Hotel");
        tb.showReservations();
    }
}


