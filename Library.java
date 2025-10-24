/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.library;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

public class Library {
    ArrayList<String> books = new ArrayList<>();
    public void add(String b) { books.add(b); }
    public void remove(String b) { books.remove(b); }
    public void show() { System.out.println("Books: " + books); }
    
    public static void main(String[] args) {
        Library library = new Library();
        library.add("NATIONAL GEOGRAPHIC");
        library.add("DICTIONARY");
        library.show();
        library.remove("DICTIONARY");
        library.show();
    }
}
