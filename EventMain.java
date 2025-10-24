/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eventmain;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

class Event {
    String name, date, location;

    Event(String name, String date, String location) {
        this.date = date;
        this.name = name;
        this.location = location;
    }
    public void showDetails() {
        System.out.println("Event: " + name);
        System.out.println("Date: " + date);
        System.out.println("Location: " + location);
    }
    boolean hasConflict(Event other) {
        return this.date.equals(other.date) && this.location.equals(other.location);
    }
}
class Seminar extends Event {
    int numberOfSpeakers;
    Seminar(String name, String date, String location, int numberOfSpeakers) {
        super(name, date, location);
        this.numberOfSpeakers = numberOfSpeakers;
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Speakers: " + numberOfSpeakers);
    }
}
class MusicalPerformance extends Event {
    List<String> performers = new ArrayList<>();

    MusicalPerformance(String name, String date, String location, List<String> performers) {
        super(name, date, location);
        this.performers = performers;
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Performers: " + performers);
    }
}
public class EventMain {
    public static void main(String[] args) {
        Seminar seminar = new Seminar("Buganihan Fest", "2025-11-10", "smx convention center", 3);
        MusicalPerformance concert = new MusicalPerformance(
            "Aurora Fest", "2025-11-10", "Crocodile Park Davao City", Arrays.asList("Parokya ni Edgar")
        );
        System.out.println("Seminar Details:");
        seminar.showDetails();
        System.out.println("\nMusical Performance Details:");
        concert.showDetails();
        System.out.println("\nChecking for schedule conflicts...");
        if (seminar.hasConflict(concert))
            System.out.println("Conflict detected both events are same time and place.");
        else
            System.out.println("No conflict detected.");
    }
}
