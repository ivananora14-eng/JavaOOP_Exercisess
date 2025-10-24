/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.electronicmain;

/**
 *
 * @author Aubrey Rose Doromal
 */

class ElectronicsProduct {
    int productID;
    String name;
    double price;

    ElectronicsProduct(int productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }
    public void applyDiscount(double discountPercent) {
        price -= price * (discountPercent / 100);
        System.out.println("Discount of " + discountPercent + "% applied. New price: " + price);
    }
    double getFinalPrice() {
        return price;
    }
    public void showDetails() {
        System.out.println("Product ID: " + productID);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}
class WashingMachine extends ElectronicsProduct {
    int warranty; 
    WashingMachine(int productID, String name, double price, int warranty) {
        super(productID, name, price);
        this.warranty = warranty;
    }
    public void extendWarranty(int extraYears) {
        warranty += extraYears;
        System.out.println("Warrranty extended by " + extraYears + " year(s). Total warranty: " + warranty + " years.");
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Warranty: " + warranty + " years");
    }
}
public class ElectronicMain {
    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine(101, "Samsung", 35000, 2);
        wm.showDetails();
        wm.applyDiscount(10);
        wm.extendWarranty(1);
        System.out.println("Final Price: " + wm.getFinalPrice());
    }
}
