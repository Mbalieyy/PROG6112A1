/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
public class Inpatient extends Patient {
    
      private int wardNumber;
    private int bedNumber;

    // Constructor using super()
    public Inpatient(String patientId, String name, String surname, int wardNumber, int bedNumber) {
        super(patientId, name, surname, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    // Getters and Setters
    public int getWardNumber() { return wardNumber; }
    public void setWardNumber(int wardNumber) { this.wardNumber = wardNumber; }
    
    public int getBedNumber() { return bedNumber; }
    public void setBedNumber(int bedNumber) { this.bedNumber = bedNumber; }

    // Overriding the displayDetails method
    @Override
    public void displayDetails() {
        super.displayDetails(); // Call parent method first
        System.out.println("Ward: " + wardNumber + " | Bed: " + bedNumber);
    }
}
