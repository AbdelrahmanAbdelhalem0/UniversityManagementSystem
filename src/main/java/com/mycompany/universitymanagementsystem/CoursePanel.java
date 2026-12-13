
package com.mycompany.universitymanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class CoursePanel extends JPanel {
private ArrayList<Course> courses;
    private ArrayList<Professor> professors;

    private JTextField idField, nameField, hoursField;
    private JComboBox<Professor> professorCombo;

    private DefaultTableModel model;
    private JTable table;

    public CoursePanel(ArrayList<Course> courses,
                       ArrayList<Professor> professors) {

        this.courses = courses;
        this.professors = professors;

        setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel("Course Management");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // Form
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        hoursField = new JTextField();

        professorCombo = new JComboBox<>();

        refreshProfessorCombo();

        JButton addButton = new JButton("Add Course");
        JButton deleteButton = new JButton("Delete Course");

        form.add(new JLabel("Course ID:"));
        form.add(idField);

        form.add(new JLabel("Course Name:"));
        form.add(nameField);

        form.add(new JLabel("Credit Hours:"));
        form.add(hoursField);

        form.add(new JLabel("Professor:"));
        form.add(professorCombo);

        form.add(addButton);
        form.add(deleteButton);

        add(form, BorderLayout.WEST);

        // Table
        String[] columns = {
            "Course ID",
            "Course Name",
            "Credit Hours",
            "Professor",
            "Students"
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
        addButton.addActionListener(e -> addCourse());
        deleteButton.addActionListener(e -> deleteCourse());

        refreshTable();
    }

    // Add Course
    private void addCourse() {

        try {
            String idText = idField.getText().trim();
            String name = nameField.getText().trim();
            String hoursText = hoursField.getText().trim();

            // Check empty fields
            if (idText.isEmpty() || name.isEmpty() || hoursText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please fill all fields.");
                return;
            }

            // Convert String to int
            int id = Integer.parseInt(idText);
            int hours = Integer.parseInt(hoursText);

            // Check positive values
            if (id <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Course ID must be greater than zero.");
                return;
            }

            if (hours <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Credit hours must be greater than zero.");
                return;
            }

            // Check duplicate ID
            for (Course c : courses) {
                if (c.getCourseId() == id) {
                    JOptionPane.showMessageDialog(this,
                        "This Course ID already exists.");
                    return;
                }
            }

            // Check professor selection
            Professor selectedProfessor =
                (Professor) professorCombo.getSelectedItem();

            if (selectedProfessor == null) {
                JOptionPane.showMessageDialog(this,
                    "Please add a professor first.");
                return;
            }

            // Create Course
            Course course = new Course(id, name, hours);

            // Assign Professor
            course.assignProfessor(selectedProfessor);

            // Add Course to ArrayList
            courses.add(course);

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(this,
                "Course added successfully!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Course ID and Credit Hours must be valid numbers.");
        }
    }

    // Delete Course
    private void deleteCourse() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a course first.");
            return;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);

        int id = Integer.parseInt(
            model.getValueAt(modelRow, 0).toString()
        );

        courses.removeIf(c -> c.getCourseId() == id);

        refreshTable();

        JOptionPane.showMessageDialog(this,
            "Course deleted successfully!");
    }

    // Refresh Table
    private void refreshTable() {

        model.setRowCount(0);

        for (Course c : courses) {

            String professorName = "Not Assigned";

            if (c.getProfessor() != null) {
                professorName = c.getProfessor().getName();
            }

            model.addRow(new Object[]{
                c.getCourseId(),
                c.getCourseName(),
                c.getCreditHours(),
                professorName,
                c.getStudentCount()
            });
        }
    }

    // Refresh Professor ComboBox
    public void refreshProfessorCombo() {

        professorCombo.removeAllItems();

        for (Professor p : professors) {
            professorCombo.addItem(p);
        }
    }

    // Clear Fields
    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        hoursField.setText("");

        professorCombo.setSelectedIndex(-1);
    }
    
}
