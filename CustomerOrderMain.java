/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.customerordermain;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.time.LocalDate;

class CustomerOrder {
    int orderID;
    String customer;
    LocalDate orderDate;

    CustomerOrder(int orderID, String customer, LocalDate orderDate) {
        this.orderID = orderID;
        this.customer = customer;
        this.orderDate = orderDate;
    }
    public void showDetails() {
        System.out.println("Order ID: " + orderID);
        System.out.println("Customer: " + customer);
        System.out.println("Order Date: " + orderDate);
    }
}
class OnlineOrder extends CustomerOrder {
    String deliveryAddress;
    String trackingNumber;
    String trackingStatus;
    OnlineOrder(int orderID, String customer, LocalDate orderDate, String deliveryAddress, String trackingNumber) {
        super(orderID, customer, orderDate);
        this.deliveryAddress = deliveryAddress;
        this.trackingNumber = trackingNumber;
        this.trackingStatus = "Processing";
    }
    public void calculateDeliveryTime() {
        int days = deliveryAddress.toLowerCase().contains("tagum") ? 2 : 5;
        LocalDate estimatedDate = orderDate.plusDays(days);
        System.out.println("Estimated Delivery Date: " + estimatedDate);
    }
    public void updateTrackingStatus(String status) {
        trackingStatus = status;
        System.out.println("Tracking Updated: " + trackingStatus);
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Delivery Address: " + deliveryAddress);
        System.out.println("Tracking Number: " + trackingNumber);
        System.out.println("Tracking Status: " + trackingStatus);
    }
}
public class CustomerOrderMain {
    public static void main(String[] args) {
        OnlineOrder order = new OnlineOrder(101, "Lino Doromal", LocalDate.of(2025, 10, 24), "Tagum City", "TRK91245");
        order.showDetails();
        order.calculateDeliveryTime();
        order.updateTrackingStatus("Shipped");
        order.showDetails();
    }
}

