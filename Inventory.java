/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inventory;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

public class Inventory {
    ArrayList<String> product = new ArrayList<>();
    ArrayList<Integer> quantities = new ArrayList<>();

    public void add(String name, int quantity) {
        product.add(name);
        quantities.add(quantity);
    }
    public void remove(String name) {
        int i = product.indexOf(name);
        if (i != -1) {
            product.remove(i);
            quantities.remove(i);
            System.out.println(name + " removed.");
        } else {
            System.out.println(name + " not found.");
        }
    }
    public void checkLow(int limit) {
        for (int i = 0; i < product.size(); i++)
            if (quantities.get(i) < limit)
                System.out.println(product.get(i) + " low: " + quantities.get(i));
    }
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.add("Avocado", 5);
        inv.add("Melon", 3);
        inv.checkLow(10);
        inv.remove("Melon");
    }
}
