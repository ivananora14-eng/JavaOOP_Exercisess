/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.reservationmain;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.time.LocalDate;

class Reservation {
    int reservationID;
    String customerName;
    LocalDate date;

    Reservation(int id, String name, LocalDate date) {
        this.reservationID = id;
        this.customerName = name;
        this.date = date;
    }
    public void showDetails() {
        System.out.println("Reservation ID: " + reservationID);
        System.out.println("Customer: " + customerName);
        System.out.println("Date: " + date);
    }
    public void checkStatus() {
        System.out.println("Reservation is confirmed.");
    }
}
class ResortReservation extends Reservation {
    int roomNumber;

    ResortReservation(int id, String name, LocalDate date, int roomNumber) {
        super(id, name, date);
        this.roomNumber = roomNumber;
    }
    public void modifyReservation(int newRoom, LocalDate newDate) {
        this.roomNumber = newRoom;
        this.date = newDate;
        System.out.println("Resort reservation updated!");
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Room Number: " + roomNumber);
    }
}
class RailwayReservation extends Reservation {
    String seatNumber;

    RailwayReservation(int id, String name, LocalDate date, String seatNumber) {
        super(id, name, date);
        this.seatNumber = seatNumber;
    }

    void modifyReservation(String newSeat, LocalDate newDate) {
        this.seatNumber = newSeat;
        this.date = newDate;
        System.out.println("Railway reservation updated");
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Seat Number: " + seatNumber);
    }
}
public class ReservationMain {
    public static void main(String[] args) {
        ResortReservation resort = new ResortReservation(101, "Dave Doromal", LocalDate.of(2025, 10, 24), 305);
        RailwayReservation train = new RailwayReservation(202, "Albert Tabada", LocalDate.of(2025, 10, 25), "12A");

        System.out.println("Resort Reservation:");
        resort.showDetails();
        resort.checkStatus();
        resort.modifyReservation(310, LocalDate.of(2025, 10, 26));
        resort.showDetails();

        System.out.println("\nRailway Reservation:");
        train.showDetails();
        train.checkStatus();
        train.modifyReservation("15B", LocalDate.of(2025, 10, 27));
        train.showDetails();
    }
}

