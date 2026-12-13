
package com.mycompany.universitymanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private CoursePanel coursePanel;
    private DepartmentPanel departmentPanel;
    private EnrollmentPanel enrollmentPanel;
    private DashboardPanel dashboardPanel;
    
    private ArrayList<Professor> professors;
    private ArrayList<Course> courses;
    private ArrayList<Student> students;
    private ArrayList<Department> departments;
    private ArrayList<Enrollment> enrollments;
    
    public MainFrame(
            ArrayList<Student> students ,
            ArrayList<Professor> professors,
            ArrayList<Course> courses, 
            ArrayList<Department> departments,
            ArrayList<Enrollment> enrollments) {

        this.students = students;
        this.professors = professors;
        this.courses = courses;
        this.departments = departments;
        this.enrollments = enrollments;
        
        setTitle("University Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6, 1, 5, 5));
        
        JButton homeBtn = new JButton("Dashboard");
        JButton studentBtn = new JButton("Students");
        JButton professorBtn = new JButton("Professors");
        JButton courseBtn = new JButton("Courses");
        JButton departmentBtn = new JButton("Departments");
        JButton enrollmentBtn = new JButton("Enrollment");
        
        sidebar.add(homeBtn);
        sidebar.add(studentBtn);
        sidebar.add(professorBtn);
        sidebar.add(courseBtn);
        sidebar.add(departmentBtn);
        sidebar.add(enrollmentBtn);

        // Main content
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        
        mainPanel.add(new StudentPanel(students), "Students");
        mainPanel.add(
            new ProfessorPanel(professors),
            "Professors"
            );
        coursePanel = new CoursePanel(courses, professors);
        mainPanel.add(coursePanel, "Courses");
        
        departmentPanel = new DepartmentPanel(
            departments, professors, courses
        );
        mainPanel.add(departmentPanel, "Departments");
        
        enrollmentPanel = new EnrollmentPanel(
            students, courses, enrollments
        );
        mainPanel.add(enrollmentPanel, "Enrollment");

        dashboardPanel = new DashboardPanel(
                students,
                professors,
                courses,
                departments,
                enrollments,
                () -> showPage("Students"),
                () -> showPage("Professors"),
                () -> showPage("Courses"),
                () -> showPage("Enrollment")
        );
        mainPanel.add(dashboardPanel, "Dashboard");
        
        // Button Actions
        homeBtn.addActionListener(e -> {
            dashboardPanel.refreshDashboard();
            showPage("Dashboard");
        });
        studentBtn.addActionListener(e -> showPage("Students"));
        professorBtn.addActionListener(e -> showPage("Professors"));
        courseBtn.addActionListener(e -> {
            coursePanel.refreshProfessorCombo();
            showPage("Courses");
        });
        departmentBtn.addActionListener(e -> {
            departmentPanel.refreshProfessorCombo();
            departmentPanel.refreshCourseCombo();
            showPage("Departments");
        });
        enrollmentBtn.addActionListener(e -> {
            enrollmentPanel.refreshStudentCombo();
            enrollmentPanel.refreshCourseCombo();
            showPage("Enrollment");
        });

        add(sidebar, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);

        showPage("Dashboard");
        setVisible(true);
    }

    private void showPage(String page) {
        cardLayout.show(mainPanel, page);
    }

    private JPanel createPage(String title) {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 25));

        panel.add(label, BorderLayout.CENTER);

        return panel;
    }
}
