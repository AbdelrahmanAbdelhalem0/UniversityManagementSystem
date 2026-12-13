
package com.mycompany.universitymanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class DepartmentPanel extends JPanel {
    private ArrayList<Department> departments;
    private ArrayList<Professor> professors;
    private ArrayList<Course> courses;

    private JTextField nameField;

    private JComboBox<Professor> professorCombo;
    private JComboBox<Course> courseCombo;

    private DefaultTableModel model;
    private JTable table;

    public DepartmentPanel(ArrayList<Department> departments,
                           ArrayList<Professor> professors,
                           ArrayList<Course> courses) {

        this.departments = departments;
        this.professors = professors;
        this.courses = courses;

        setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel("Department Management");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // Form
        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));

        nameField = new JTextField();

        professorCombo = new JComboBox<>();
        courseCombo = new JComboBox<>();

        refreshProfessorCombo();
        refreshCourseCombo();

        // Display Professor names in ComboBox
        professorCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof Professor) {
                    Professor p = (Professor) value;
                    setText(p.getName() + " (ID: " + p.getId() + ")");
                }

                return this;
            }
        });

        // Display Course names in ComboBox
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

        JButton addDepartmentButton = new JButton("Add Department");
        JButton deleteDepartmentButton = new JButton("Delete Department");
        JButton addProfessorButton = new JButton("Add Professor to Department");
        JButton addCourseButton = new JButton("Add Course to Department");

        form.add(new JLabel("Department Name:"));
        form.add(nameField);

        form.add(addDepartmentButton);
        form.add(deleteDepartmentButton);

        form.add(new JLabel("Select Professor:"));
        form.add(professorCombo);

        form.add(new JLabel("Professor Action:"));
        form.add(addProfessorButton);

        form.add(new JLabel("Select Course:"));
        form.add(courseCombo);

        form.add(new JLabel("Course Action:"));
        form.add(addCourseButton);

        form.add(new JLabel(""));
        form.add(new JLabel("Select a department from the table first."));

        add(form, BorderLayout.WEST);

        // Table
        String[] columns = {
            "Department Name",
            "Professors Count",
            "Courses Count"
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
        addDepartmentButton.addActionListener(e -> addDepartment());
        deleteDepartmentButton.addActionListener(e -> deleteDepartment());
        addProfessorButton.addActionListener(e -> addProfessorToDepartment());
        addCourseButton.addActionListener(e -> addCourseToDepartment());

        refreshTable();
    }

    // Add Department
    private void addDepartment() {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter department name.");
            return;
        }

        // Check duplicate name
        for (Department d : departments) {
            if (d.getDepartmentName().equalsIgnoreCase(name)) {
                JOptionPane.showMessageDialog(this,
                    "This department already exists.");
                return;
            }
        }

        Department department = new Department(name);

        departments.add(department);

        refreshTable();

        nameField.setText("");

        JOptionPane.showMessageDialog(this,
            "Department added successfully!");
    }

    // Delete Department
    private void deleteDepartment() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a department first.");
            return;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);

        String name = model.getValueAt(modelRow, 0).toString();

        departments.removeIf(d ->
            d.getDepartmentName().equals(name)
        );

        refreshTable();

        JOptionPane.showMessageDialog(this,
            "Department deleted successfully!");
    }

    // Add Professor to Selected Department
    private void addProfessorToDepartment() {

        Department department = getSelectedDepartment();

        if (department == null) {
            return;
        }

        Professor professor =
            (Professor) professorCombo.getSelectedItem();

        if (professor == null) {
            JOptionPane.showMessageDialog(this,
                "Please add a professor first.");
            return;
        }

        if (department.getProfessors().contains(professor)) {
            JOptionPane.showMessageDialog(this,
                "This professor is already in this department.");
            return;
        }

        department.addProfessor(professor);

        refreshTable();

        JOptionPane.showMessageDialog(this,
            "Professor added to department successfully!");
    }

    // Add Course to Selected Department
    private void addCourseToDepartment() {

        Department department = getSelectedDepartment();

        if (department == null) {
            return;
        }

        Course course = (Course) courseCombo.getSelectedItem();

        if (course == null) {
            JOptionPane.showMessageDialog(this,
                "Please add a course first.");
            return;
        }

        if (department.getCourses().contains(course)) {
            JOptionPane.showMessageDialog(this,
                "This course is already in this department.");
            return;
        }

        department.addCourse(course);

        refreshTable();

        JOptionPane.showMessageDialog(this,
            "Course added to department successfully!");
    }

    // Get Selected Department
    private Department getSelectedDepartment() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a department from the table first.");
            return null;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);

        String name = model.getValueAt(modelRow, 0).toString();

        for (Department d : departments) {
            if (d.getDepartmentName().equals(name)) {
                return d;
            }
        }

        return null;
    }

    // Refresh Table
    private void refreshTable() {

        model.setRowCount(0);

        for (Department d : departments) {

            model.addRow(new Object[]{
                d.getDepartmentName(),
                d.getProfessors().size(),
                d.getCourses().size()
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

    // Refresh Course ComboBox
    public void refreshCourseCombo() {

        courseCombo.removeAllItems();

        for (Course c : courses) {
            courseCombo.addItem(c);
        }
    }
}
