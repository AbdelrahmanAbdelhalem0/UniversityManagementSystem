
package com.mycompany.universitymanagementsystem;

import java.util.ArrayList;

public class Course {
    private int courseId;
    private String courseName;
    private int creditHours;
    private ArrayList<Student> students;
    private Professor professor;

    public Course(int courseId, String courseName, int creditHours) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.creditHours = creditHours;
        students = new ArrayList<>();
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public Professor getProfessor() {
        return professor;
    }
    
    public int getStudentCount() {
        return students.size();
    }
    
    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    public void assignProfessor(Professor professor) {
        this.professor = professor;
    }
    
    public void displayCourse() {
        System.out.println("\nCourse ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Credit Hours: " + creditHours);

        if (professor != null) {
            System.out.println("Professor: " + professor.getName());
        }

        System.out.println("Enrolled Students: " + students.size());
    }
    
    public void removeStudent(Student student) {
        students.remove(student);
    }
}
