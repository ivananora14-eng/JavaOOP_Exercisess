/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.movie;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

class Movie {
    String title, director;
    List<String> actors  = new ArrayList<>();
    List<String> reviews = new ArrayList<>(); 
    
    Movie(String title, String director) {
        this.title = title;
        this.director = director;
    }
    public void addActor(String actor) { actors.add(actor); }
    public void addReview(String review) { reviews.add(review); }
    
    public void showReviews() {
        System.out.println("Reviews for \"" + title + "\":");
        if (reviews.isEmpty())
            System.out.println("No reviews yet.");
        else
            for (String r : reviews)
                System.out.println("- "+ r);
    }
    void showInfo() {
        System.out.println(title+ " (Directed by "+ director+ ")");
        System.out.println("Actors:"+ actors);
    }
    public static void main(String[] args) {
        Movie movie = new Movie("Mission Impossible: Ghost Protocol", "Phillip Bradley Bird");
        movie.addActor("Tom Cruise");
        movie.addActor("Jeremy Renner");
        movie.addActor("Simon Pegg");
        movie.addReview("Nonstop action and breathtaking stunts!");
        movie.addReview("The Burj Khalifa scene is iconic and thrilling.");
        movie.showInfo();
        movie.showReviews();
    }
}


