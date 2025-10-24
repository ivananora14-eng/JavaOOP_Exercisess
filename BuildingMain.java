/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.buildingmain;

/**
 *
 * @author Aubrey Rose Doromal
 */

class Building {
    String address;
    int floors;
    double totalArea;

    Building(String address, int floors, double totalArea) {
        this.address = address;
        this.floors = floors;
        this.totalArea = totalArea;
    }
    public void showDetails() {
        System.out.println("Address: " + address);
        System.out.println("Floors: " + floors);
        System.out.println("Total Area: " + totalArea + " sq.m");
    }
}
class ResidentialBuilding extends Building {
    int apartments;
    double rentPerApartment;

    ResidentialBuilding(String address, int floors, double totalArea, int apartments, double rentPerApartment) {
        super(address, floors, totalArea);
        this.apartments = apartments;
        this.rentPerApartment = rentPerApartment;
    }
    double calculateTotalRent() {
        return apartments * rentPerApartment;
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Apartments: " + apartments);
        System.out.println("Total Rent: " + calculateTotalRent());
    }
}
class CommercialBuilding extends Building {
    double officeSpace;
    double rentPerSqM;
    CommercialBuilding(String address, int floors, double totalArea, double officeSpace, double rentPerSqM) {
        super(address, floors, totalArea);
        this.officeSpace = officeSpace;
        this.rentPerSqM = rentPerSqM;
    }
    double calculateTotalRent() {
        return officeSpace * rentPerSqM;
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Office Space: " + officeSpace + " sq.m");
        System.out.println("Total Rent: " + calculateTotalRent());
    }
}
public class BuildingMain {
    public static void main(String[] args) {
        ResidentialBuilding rb = new ResidentialBuilding("Bantacan St", 5, 2000, 20, 15000);
        CommercialBuilding cb = new CommercialBuilding(" 10 Business Ave", 3, 5000, 3000, 800);
        System.out.println("Residential Building Details:");
        rb.showDetails();
        System.out.println("\nCommercial Building Details:");
        cb.showDetails();
    }
}
