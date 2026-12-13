
package com.mycompany.universitymanagementsystem;

import java.util.ArrayList;

public class Student extends Person {
    private String major;
    private ArrayList<Course> courses;

    public Student(int id, String name, String email, String major) {
        super(id, name, email);
        this.major = major;
        this.courses = new ArrayList<>();
    }

    public String getMajor() {
        return major;
    }
    
    public void enroll(Course course){
        if(!courses.contains(course)){
            courses.add(course);
            course.addStudent(this);
            System.out.println("Student enrolled successfully.");
        }else{
            System.out.println("Student already enrolled.");
        }
    }
    public void enroll(Course course, String semester) {
      enroll(course);
      System.out.println("Semester: " + semester);
    }
    
    public void displayCourses() {
        System.out.println("Courses of " + getName() + ":");

        for (Course course : courses) {
            System.out.println(course.getCourseName());
        }
    }
    
    @Override
    public void displayInfo() {
        System.out.println("\nStudent ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Major: " + major);
    }
    
    public void removeCourse(Course course) {
        courses.remove(course);
    }
}
