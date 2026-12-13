
package com.mycompany.universitymanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentPanel extends JPanel{
    private ArrayList<Student> students;

    private JTextField idField;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField majorField;

    private DefaultTableModel tableModel;
    private JTable table;

    public StudentPanel(ArrayList<Student> students) {

        this.students = students;

        setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel("Student Management");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        add(title, BorderLayout.NORTH);

        // Input Form
        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        emailField = new JTextField();
        majorField = new JTextField();

        JButton addButton = new JButton("Add Student");
        JButton deleteButton = new JButton("Delete Student");

        form.add(new JLabel("Student ID:"));
        form.add(idField);

        form.add(new JLabel("Name:"));
        form.add(nameField);

        form.add(new JLabel("Email:"));
        form.add(emailField);

        form.add(new JLabel("Major:"));
        form.add(majorField);

        form.add(addButton);
        form.add(deleteButton);

        add(form, BorderLayout.WEST);

        // Table
        String[] columns = {
            "ID", "Name", "Email", "Major"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Button Events
        addButton.addActionListener(e -> addStudent());

        deleteButton.addActionListener(e -> deleteStudent());

        refreshTable();
    }

    private void addStudent() {

        try {

            int id = Integer.parseInt(idField.getText());

            String name = nameField.getText();
            String email = emailField.getText();
            String major = majorField.getText();

            if (name.isEmpty() || email.isEmpty() || major.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }

            for (Student student : students) {
                if (student.getId() == id) {
                    JOptionPane.showMessageDialog(this,
                            "Student ID already exists!");
                    return;
                }
            }

            Student student = new Student(id, name, email, major);

            students.add(student);

            refreshTable();

            clearFields();

            JOptionPane.showMessageDialog(this,
                    "Student added successfully!");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid ID!");
        }
    }

    private void deleteStudent() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a student!");
            return;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);
        int id = (int) tableModel.getValueAt(modelRow, 0);

        students.removeIf(student -> student.getId() == id);

        refreshTable();

        JOptionPane.showMessageDialog(this,
                "Student deleted successfully!");
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Student student : students) {

            tableModel.addRow(new Object[]{
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getMajor()
            });
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        majorField.setText("");
    }
}
