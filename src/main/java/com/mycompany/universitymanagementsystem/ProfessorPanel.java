
package com.mycompany.universitymanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ProfessorPanel extends JPanel{
    private ArrayList<Professor> professors;

    private JTextField idField;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField specializationField;
    private JTextField salaryField;

    private DefaultTableModel model;
    private JTable table;

    public ProfessorPanel(ArrayList<Professor> professors) {

        this.professors = professors;

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Professor Management");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        emailField = new JTextField();
        specializationField = new JTextField();
        salaryField = new JTextField();

        JButton addButton = new JButton("Add Professor");
        JButton deleteButton = new JButton("Delete Professor");

        form.add(new JLabel("Professor ID:"));
        form.add(idField);

        form.add(new JLabel("Name:"));
        form.add(nameField);

        form.add(new JLabel("Email:"));
        form.add(emailField);

        form.add(new JLabel("Specialization:"));
        form.add(specializationField);

        form.add(new JLabel("Salary:"));
        form.add(salaryField);

        form.add(addButton);
        form.add(deleteButton);

        add(form, BorderLayout.WEST);

        String[] columns = {
            "ID", "Name", "Email", "Specialization", "Salary"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        addButton.addActionListener(e -> addProfessor());

        deleteButton.addActionListener(e -> deleteProfessor());

        refreshTable();
    }

    private void addProfessor() {

        try {

            int id = Integer.parseInt(idField.getText());

            String name = nameField.getText();
            String email = emailField.getText();
            String specialization = specializationField.getText();

            double salary = Double.parseDouble(salaryField.getText());

            if (name.isEmpty() || email.isEmpty()
                    || specialization.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }

            for (Professor p : professors) {

                if (p.getId() == id) {

                    JOptionPane.showMessageDialog(this,
                            "Professor ID already exists!");
                    return;
                }
            }

            Professor professor = new Professor(
                    id, name, email, specialization, salary
            );

            professors.add(professor);

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(this,
                    "Professor added successfully!");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid ID and Salary!");
        }
    }

    private void deleteProfessor() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select a professor!");

            return;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);
        int id = (int) model.getValueAt(modelRow, 0);

        professors.removeIf(p -> p.getId() == id);

        refreshTable();

        JOptionPane.showMessageDialog(this,
                "Professor deleted successfully!");
    }

    private void refreshTable() {

        model.setRowCount(0);

        for (Professor p : professors) {

            model.addRow(new Object[]{
                p.getId(),
                p.getName(),
                p.getEmail(),
                p.getSpecialization(),
                p.getSalary()
            });
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        specializationField.setText("");
        salaryField.setText("");
    }
}
