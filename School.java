/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.school;

/**
 *
 * @author Aubrey Rose Doromal
 */
import java.util.ArrayList;

public class School {
    ArrayList<String> students , teachers, classes = new ArrayList<>();
 
    public void addStudent(String s) { students.add(s); }
    public void removeStudent(String s) { students.remove(s); }
    public void addTeacher(String t) { teachers.add(t); }
    public void removeTeacher(String t) { teachers.remove(t); }
    public void createClass(String c) { classes.add(c); }
    
    public void showInfo() {
        System.out.println("Students: " + students);
        System.out.println("Teachers: " + teachers);
        System.out.println("Classes: " + classes);
    }
    public static void main(String[] args) {
        School sch = new School();
        sch.addStudent("Ivan");
        sch.addStudent("Dave");
        sch.addTeacher("Sir.Jobo");
        sch.createClass("PE 102");
        sch.showInfo();
        sch.removeStudent("Ivan");
        sch.removeTeacher("Sir.Jobo");
        sch.showInfo();
    }
}
