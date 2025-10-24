/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.customermain;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

class Customer {
    String name, email,purchase;
    ArrayList<Double> purchaseHistory = new ArrayList<>();

    Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }
    public void addPurchase(double amount) {
        purchaseHistory.add(amount);
        System.out.println(name + " purchased " + amount);
    }
    double totalExpenditure() {
        double total = 0;
        for (double p : purchaseHistory)
            total += p;
        return total;
    }
    public void showInfo() {
        System.out.println("\nCustomer: " + name);
        System.out.println("Email: " + email);
        System.out.println("Total Spent: " + totalExpenditure());
    }
}
class LoyalCustomer extends Customer {
    double discountRate;
    LoyalCustomer(String name, String email, double discountRate) {
        super(name, email);
        this.discountRate = discountRate;
    }
    public void addDiscountedPurchase(double amount) {
        double discounted = amount - (amount * discountRate / 100);
        purchaseHistory.add(discounted);
      System.out.println(name + " Purchase with " + discountRate + "% discount. Final: "+ discounted);
    }
}
public class CustomerMain {
    public static void main(String[] args) {
        LoyalCustomer customer = new LoyalCustomer("Ivan", "Ivananora14@gmail.com", 10);
    customer.addPurchase(100); 
    customer.addDiscountedPurchase(50);
    customer.addPurchase(500);
  
    customer.showInfo();
    }
}
