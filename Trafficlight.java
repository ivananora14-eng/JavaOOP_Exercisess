/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trafficlight;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.Scanner;

public class Trafficlight {
    private String colors;
    private int duration;

    public Trafficlight(String initialColor, int duration) {
        this.colors = initialColor;
        this.duration = duration;
    }
    public String getColor() {
        return colors;
    }
    public int getDuration() {
        return duration;
    }
    public void changeColor() {
        switch (colors.toLowerCase()) {
            case "red":
                colors = "green";
                break;
            case "green":
                colors = "yellow";
                break;
            case "yellow":
                colors = "red";
                break;
            default:
                colors = "red";
                break;
        }
    System.out.println("Color schanged to: " + colors);
    }
    public boolean isRed() {
        return "red".equalsIgnoreCase(colors);
    }
    public boolean isGreen() {
        return "green".equalsIgnoreCase(colors);
    }
    public static void main(String[] args) {
        Trafficlight light = new Trafficlight("red", 25);

      System.out.println("Innitial:" + light.getColor()+ ", Duration:"+ light.getDuration()+ "s");
       System.out.println("Is Red?");
        System.out.println("Is Green?");
      System.out.println();
        light.changeColor();  
        
      System.out.println("Is Red?");
      System.out.println("Is Green?");
       System.out.println();

      light.changeColor();  
      System.out.println("Current:" + light.getColor());
       System.out.println();
      light.changeColor();  
      System.out.println("Current:"+ light.getColor());
    }
}

