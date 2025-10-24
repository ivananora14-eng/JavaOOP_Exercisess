/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.book;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.ArrayList;

public class Book {
    private String title;
    private String author;
    private String isbn;


    private static ArrayList<Book> collection = new ArrayList<>();


    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }


    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }
    public static void addBook(Book book) {
        collection.add(book);
        System.out.println("Book added: " + book.getTitle());
    }


    public static void removeBook(Book book) {
        if (collection.remove(book)) {
            System.out.println("Book removed: " + book.getTitle());
        } else {
            System.out.println("Book not found: " + book.getTitle());
        }
    }
    public static void displayCollection() {
        System.out.println("Curent collection:");
        for (Book book : collection) {
            System.out.println("-" + book.getTitle() + " by " + book.getAuthor() + " (isbn: " + book.getIsbn() + ")");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Book book1 = new Book("On the Origin of SpeciesS", "Charles Darwin", " 978-1416582565");
        Book book2 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565");
        Book book3 = new Book("1984", "  George Orwell", "978-0451524935 ");
        
        addBook(book1);
        addBook(book2);
        addBook(book3);
        displayCollection();
        removeBook(book2);
        displayCollection();
    }
}

