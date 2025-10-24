/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.petmain;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

class Pet {
    String name, species;
    int age;

    Pet(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }
    int ageInHumanYears() {
        return age;
    }
    public void showDetails() {
        System.out.println(species + " Name: " + name + ", Age: " + age + " (" + ageInHumanYears() + " human years)");
    }
}
class Dog extends Pet {
    String favoriteToy;
    Dog(String name, int age, String toy) {
        super(name, "Dog", age);
        this.favoriteToy = toy;
    }
    int ageInHumanYears() {
        return age * 1;
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Favorite Toy: " + favoriteToy);
    }
}
class Bird extends Pet {
    double wingspan;

    Bird(String name, int age, double wingspan) {
        super(name, "Bird", age);
        this.wingspan = wingspan;
    }
    int ageInHumanYears() {
        return age * 1;
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Wingspan: " + wingspan + " cm");
    }
}
public class PetMain {
    public static void main(String[] args) {
        Dog dog = new Dog("Bruno", 3, "Ball");
        Bird bird = new Bird("Tweet", 2, 10.5);
        System.out.println("Dog Details:");
        dog.showDetails();
        System.out.println("\nBird Details:");
        bird.showDetails();
    }
}

