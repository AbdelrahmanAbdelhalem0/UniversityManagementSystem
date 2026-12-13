
package com.mycompany.universitymanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class DashboardPanel extends JPanel {
    private ArrayList<Student> students;
    private ArrayList<Professor> professors;
    private ArrayList<Course> courses;
    private ArrayList<Department> departments;
    private ArrayList<Enrollment> enrollments;

    private JLabel studentsCount;
    private JLabel professorsCount;
    private JLabel coursesCount;
    private JLabel departmentsCount;

    private DefaultTableModel tableModel;

    public DashboardPanel(
            ArrayList<Student> students,
            ArrayList<Professor> professors,
            ArrayList<Course> courses,
            ArrayList<Department> departments,
            ArrayList<Enrollment> enrollments,
            Runnable openStudents,
            Runnable openProfessors,
            Runnable openCourses,
            Runnable openEnrollment) {

        this.students = students;
        this.professors = professors;
        this.courses = courses;
        this.departments = departments;
        this.enrollments = enrollments;

        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Header
        JLabel title = new JLabel("University Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(35, 50, 70));

        JLabel subtitle = new JLabel("Overview of university information");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 5));
        header.setOpaque(false);
        header.add(title);
        header.add(subtitle);

        // Statistics cards
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        cardsPanel.setOpaque(false);

        studentsCount = new JLabel("0");
        professorsCount = new JLabel("0");
        coursesCount = new JLabel("0");
        departmentsCount = new JLabel("0");

        cardsPanel.add(createCard("Total Students", studentsCount,
                new Color(52, 120, 246)));

        cardsPanel.add(createCard("Total Professors", professorsCount,
                new Color(30, 160, 110)));

        cardsPanel.add(createCard("Total Courses", coursesCount,
                new Color(230, 150, 45)));

        cardsPanel.add(createCard("Total Departments", departmentsCount,
                new Color(145, 90, 200)));

        // Recent enrollments
        JLabel recentTitle = new JLabel("Recent Enrollments");
        recentTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        recentTitle.setForeground(new Color(35, 50, 70));

        tableModel = new DefaultTableModel(
                new String[]{"Student ID", "Student Name",
                    "Course ID", "Course Name", "Grade"}, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel recentPanel = new JPanel(new BorderLayout(0, 10));
        recentPanel.setBackground(Color.WHITE);
        recentPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        recentPanel.add(recentTitle, BorderLayout.NORTH);
        recentPanel.add(scrollPane, BorderLayout.CENTER);

        // Quick actions
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        actionsPanel.setOpaque(false);

        actionsPanel.add(createActionButton("Add Student", openStudents));
        actionsPanel.add(createActionButton("Add Professor", openProfessors));
        actionsPanel.add(createActionButton("Add Course", openCourses));
        actionsPanel.add(createActionButton("Enroll Student", openEnrollment));

        // Main content
        JPanel centerPanel = new JPanel(new BorderLayout(0, 20));
        centerPanel.setOpaque(false);
        centerPanel.add(cardsPanel, BorderLayout.NORTH);
        centerPanel.add(recentPanel, BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout(0, 20));
        topPanel.setOpaque(false);
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(actionsPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        refreshDashboard();
    }

    private JPanel createCard(String title, JLabel count, Color color) {

        JPanel card = new JPanel(new GridLayout(2, 1, 0, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 5, 0, 0, color),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(Color.GRAY);

        count.setFont(new Font("Segoe UI", Font.BOLD, 30));
        count.setForeground(color);

        card.add(titleLabel);
        card.add(count);

        return card;
    }

    private JButton createActionButton(String text, Runnable action) {

        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBackground(new Color(45, 100, 180));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> action.run());

        return button;
    }

    public void refreshDashboard() {

        studentsCount.setText(String.valueOf(students.size()));
        professorsCount.setText(String.valueOf(professors.size()));
        coursesCount.setText(String.valueOf(courses.size()));
        departmentsCount.setText(String.valueOf(departments.size()));

        tableModel.setRowCount(0);

        int start = Math.max(0, enrollments.size() - 5);

        for (int i = enrollments.size() - 1; i >= start; i--) {

            Enrollment enrollment = enrollments.get(i);

            Student student = enrollment.getStudent();
            Course course = enrollment.getCourse();

            tableModel.addRow(new Object[]{
                student.getId(),
                student.getName(),
                course.getCourseId(),
                course.getCourseName(),
                enrollment.getGrade()
            });
        }
    }
}
