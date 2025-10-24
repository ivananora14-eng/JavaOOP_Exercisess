/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.coursemain;

/**
 *
 * @author Aubrey Rose Doromal
 */

class Course {
    String courseName, instructor;
    int credits;

    Course(String courseName, String instructor, int credits) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.credits = credits;
    }
    public void showDetails() {
        System.out.println("course: " + courseName);
        System.out.println("instructor: " + instructor);
        System.out.println("credits: " + credits);
    }
}
class OnlineCourse extends Course {
    String platforms;
    int durations;

    OnlineCourse(String courseName, String instructor, int credits, String platform, int duration) {
        super(courseName, instructor, credits);
        this.platforms = platform;
        this.durations = duration;
    }
    public void showDetails() {
        super.showDetails();
        System.out.println("Platform: " + platforms);
        System.out.println("Duration: " + durations + " hours");
    }
    public void checkCertificateEligibility() {
        if (durations >= 20)
            System.out.println("Eligible for Certificate");
        else
            System.out.println("not eligible for certificate. (Minimum 4 hours required)");
    }
}
public class CourseMain {
    public static void main(String[] args) {
        OnlineCourse course = new OnlineCourse("IT ELECT 1 2B ", "Sir. Ebrahim Dianca", 3, "Silid", 4);

        course.showDetails();
        course.checkCertificateEligibility();
    }
}

