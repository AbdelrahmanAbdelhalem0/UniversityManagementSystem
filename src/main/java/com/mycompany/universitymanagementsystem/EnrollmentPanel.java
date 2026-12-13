
package com.mycompany.universitymanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class EnrollmentPanel extends JPanel {
    private ArrayList<Student> students;
    private ArrayList<Course> courses;
    private ArrayList<Enrollment> enrollments;

    private JComboBox<Student> studentCombo;
    private JComboBox<Course> courseCombo;
    private JTextField gradeField;

    private DefaultTableModel model;
    private JTable table;

    public EnrollmentPanel(ArrayList<Student> students,
                           ArrayList<Course> courses,
                           ArrayList<Enrollment> enrollments) {

        this.students = students;
        this.courses = courses;
        this.enrollments = enrollments;

        setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel("Enrollment Management");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // Form
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        studentCombo = new JComboBox<>();
        courseCombo = new JComboBox<>();
        gradeField = new JTextField();

        refreshStudentCombo();
        refreshCourseCombo();

        // Display Student names
        studentCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof Student) {
                    Student s = (Student) value;
                    setText(s.getName() + " (ID: " + s.getId() + ")");
                }

                return this;
            }
        });

        // Display Course names
        courseCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof Course) {
                    Course c = (Course) value;
                    setText(c.getCourseName()
                        + " (ID: " + c.getCourseId() + ")");
                }

                return this;
            }
        });

        JButton enrollButton = new JButton("Enroll Student");
        JButton gradeButton = new JButton("Set Grade");
        JButton deleteButton = new JButton("Delete Enrollment");

        form.add(new JLabel("Select Student:"));
        form.add(studentCombo);

        form.add(new JLabel("Select Course:"));
        form.add(courseCombo);

        form.add(new JLabel("Grade (0 - 100):"));
        form.add(gradeField);

        form.add(enrollButton);
        form.add(gradeButton);

        form.add(new JLabel(""));
        form.add(deleteButton);

        add(form, BorderLayout.WEST);

        // Table
        String[] columns = {
            "Student ID",
            "Student Name",
            "Course ID",
            "Course Name",
            "Grade"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Button Actions
        enrollButton.addActionListener(e -> enrollStudent());
        gradeButton.addActionListener(e -> setGrade());
        deleteButton.addActionListener(e -> deleteEnrollment());

        refreshTable();
    }

    // Enroll Student
    private void enrollStudent() {

        Student student = (Student) studentCombo.getSelectedItem();
        Course course = (Course) courseCombo.getSelectedItem();

        if (student == null || course == null) {
            JOptionPane.showMessageDialog(this,
                "Please add students and courses first.");
            return;
        }

        // Check duplicate enrollment
        for (Enrollment e : enrollments) {
            if (e.getStudent() == student &&
                e.getCourse() == course) {

                JOptionPane.showMessageDialog(this,
                    "This student is already enrolled in this course.");
                return;
            }
        }

        Enrollment enrollment = new Enrollment(student, course);

        enrollments.add(enrollment);

        // Add course to student and student to course
        student.enroll(course);

        refreshTable();

        JOptionPane.showMessageDialog(this,
            "Student enrolled successfully!");
    }

    // Set Grade
    private void setGrade() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select an enrollment first.");
            return;
        }

        String gradeText = gradeField.getText().trim();

        if (gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter a grade.");
            return;
        }

        try {
            double grade = Double.parseDouble(gradeText);

            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(this,
                    "Grade must be between 0 and 100.");
                return;
            }

            int modelRow = table.convertRowIndexToModel(selectedRow);

            Enrollment enrollment = enrollments.get(modelRow);

            enrollment.setGrade(grade);

            refreshTable();

            gradeField.setText("");

            JOptionPane.showMessageDialog(this,
                "Grade updated successfully!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid number.");
        }
    }

    // Delete Enrollment
    private void deleteEnrollment() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select an enrollment first.");
            return;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);

        Enrollment enrollment = enrollments.get(modelRow);

        enrollments.remove(enrollment);

        enrollment.getStudent().removeCourse(enrollment.getCourse());

        enrollment.getCourse().removeStudent(enrollment.getStudent());

        refreshTable();

        JOptionPane.showMessageDialog(this,
            "Enrollment deleted successfully!");
    }

    // Refresh Table
    private void refreshTable() {

        model.setRowCount(0);

        for (Enrollment e : enrollments) {

            model.addRow(new Object[]{
                e.getStudent().getId(),
                e.getStudent().getName(),
                e.getCourse().getCourseId(),
                e.getCourse().getCourseName(),
                e.getGrade()
            });
        }
    }

    // Refresh Student ComboBox
    public void refreshStudentCombo() {

        studentCombo.removeAllItems();

        for (Student s : students) {
            studentCombo.addItem(s);
        }
    }

    // Refresh Course ComboBox
    public void refreshCourseCombo() {

        courseCombo.removeAllItems();

        for (Course c : courses) {
            courseCombo.addItem(c);
        }
    }
}
