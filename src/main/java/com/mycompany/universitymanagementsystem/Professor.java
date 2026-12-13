
package com.mycompany.universitymanagementsystem;

public class Professor extends Person{
    private String specialization;
    private double salary;

    public Professor(int id, String name, String email, String specialization, double salary) {
        super(id, name, email);
        this.specialization = specialization;
        this.salary = salary;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public void displayInfo() {
        System.out.println("\nProfessor ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }

    @Override
    public String toString() {
        return getName() + " (ID: " + getId() + ")";
    }
    
}
