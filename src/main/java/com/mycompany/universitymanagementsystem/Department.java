
package com.mycompany.universitymanagementsystem;

import java.util.ArrayList;

public class Department {
    private String departmentName;
    private ArrayList<Professor> professors;
    private ArrayList<Course> courses;

    public Department(String departmentName) {
        this.departmentName = departmentName;
        professors = new ArrayList<>();
        courses = new ArrayList<>();
    }
    
    public void addProfessor(Professor professor) {
        professors.add(professor);
    }
    
    public void addCourse(Course course) {
        courses.add(course);
    }
    
    public void displayDepartment() {
        System.out.println("\nDepartment: " + departmentName);

        System.out.println("\nProfessors:");

        for (Professor professor : professors) {
            System.out.println(professor.getName());
        }

        System.out.println("\nCourses:");

        for (Course course : courses) {
            System.out.println(course.getCourseName());
        }
    }
    public String getDepartmentName() {
        return departmentName;
    }

    public ArrayList<Professor> getProfessors() {
        return professors;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }
}
