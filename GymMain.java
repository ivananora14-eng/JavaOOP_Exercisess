/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gymmain;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.*;

class GymMembership {
    String memberName;
    String membershipType; 
    int durationMonths;

    GymMembership(String name, String type, int duration) {
        this.memberName = name;
        this.membershipType = type;
        this.durationMonths = duration;
    }
    double calculateFee() {
        double monthlyFee = membershipType.equalsIgnoreCase("Premium") ? 100 : 50;
        return monthlyFee * durationMonths;
    }
    public void checkSpecialOffer() {
        if (durationMonths >= 12) {
            System.out.println(memberName + " is eligible for a 10% discount for long-term membership!");
        } else {
            System.out.println(memberName + " has no special offers.");
        }
    }
    public void showDetails() {
        System.out.println("Member: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + durationMonths + " months");
        System.out.println("Fee: P" + calculateFee());
    }
}
class PremiumMembership extends GymMembership {
    boolean personalTrainer;
    boolean spaAccess;
    PremiumMembership(String name, int duration, boolean trainer, boolean spa) {
        super(name, "Premium", duration);
        this.personalTrainer = trainer;
        this.spaAccess = spa;
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Personal Trainer: " + (personalTrainer ? "Yes" : "No"));
        System.out.println("Spa Access: " + (spaAccess ? "Yes" : "No"));
    }
}
public class GymMain {
    public static void main(String[] args) {
        GymMembership standard = new GymMembership("Albert", "Standard", 6);
        PremiumMembership premium = new PremiumMembership("Ivan", 12, true, true);
        System.out.println("Standard Membership:");
        standard.showDetails();
        standard.checkSpecialOffer();
        System.out.println("\nPremium Membership:");
        premium.showDetails();
        premium.checkSpecialOffer();
    }
}

