/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
public class Patient {
        private String patientId;
    private String name;
    private String surname;
    private PatientCategory category;

    // Constructor
    public Patient(String patientId, String name, String surname, PatientCategory category) {
        this.patientId = patientId;
        this.name = name;
        this.surname = surname;
        this.category = category;
    }

    // Getters and Setters (Encapsulation)
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public PatientCategory getCategory() { return category; }
    public void setCategory(PatientCategory category) { this.category = category; }

    // Method to be overridden
    public void displayDetails() {
        System.out.println("ID: " + patientId + " | Name: " + name + " " + surname + " | Category: " + category);
    }
    
}
