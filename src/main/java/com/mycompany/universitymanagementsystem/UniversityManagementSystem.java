package com.mycompany.universitymanagementsystem;

import java.util.ArrayList;
import javax.swing.SwingUtilities;

public class UniversityManagementSystem {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Professor> professors = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();
        ArrayList<Department> departments = new ArrayList<>();
        ArrayList<Enrollment> enrollments = new ArrayList<>();
        
        students.add(new Student(
                1, "Mohamed",
                "mohamed@gmail.com",
                "Computer Engineering"
        ));

        students.add(new Student(
                2, "Omar",
                "omar@gmail.com",
                "Computer Engineering"
        ));
        
        professors.add(new Professor(
            101,
            "Ahmed Ali",
            "ahmed@university.com",
            "Computer Science",
            15000
        ));

        SwingUtilities.invokeLater(() ->
            new MainFrame(students, professors, courses, departments, enrollments)
        );
        
    }
}
