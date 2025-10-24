/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.restaurant;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

class Restaurant {
    List<String> menuItems = new ArrayList<>();
    List<Double> prices = new ArrayList<>();
    List<Integer> ratings = new ArrayList<>();

    public void addItem(String name, double price, int rating) {
        menuItems.add(name);
        prices.add(price);
        ratings.add(rating);
    }
    public void removeItem(String name) {
        int index = menuItems.indexOf(name);
        if (index != -1) {
            menuItems.remove(index);
            prices.remove(index);
            ratings.remove(index);
            System.out.println(name +"removed from the menu.");
        } 
    }
    double getAverageRating() {
        if (ratings.isEmpty()) return 0;
        int total = 0;
        for (int r : ratings) total += r;
        return (double) total / ratings.size();
    }
    public void showMenu() {
        System.out.println("Welcome to IT Restaurant");
        for (int i = 0; i < menuItems.size(); i++) {
            System.out.println(menuItems.get(i) +" - $"+ prices.get(i)+" (Rating:"+ ratings.get(i)+")");
        }
        System.out.println("Average Rating: " + getAverageRating());
        System.out.println();
    }
    public static void main(String[] args) {
        Restaurant myResto = new Restaurant();
        myResto.addItem("Jazz", 2, 3);
        myResto.addItem("Sisig", 3, 5);
        myResto.addItem("Mountain Dew", 2, 3);
        myResto.showMenu();
        myResto.removeItem("Mountain Dew");
        myResto.showMenu();
    }
}

