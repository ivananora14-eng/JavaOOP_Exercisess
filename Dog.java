/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dog;

/**
 *
 * @author Aubrey Rose Doromal
 */
public class Dog {
    private String name;
    private String breed;

    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }
    public void printDogDetails() {
    System.out.println("Dogs Name: " + name + ", Breed: " + breed);
    }
    public static void main(String[] args) {
      
        Dog dog1 = new Dog("Seven", "Shetshoe");
        Dog dog2 = new Dog("bert", "Bisakol");
        dog1.printDogDetails();
        dog2.printDogDetails();
    }
}