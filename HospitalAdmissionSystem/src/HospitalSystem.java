/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */// HospitalSystem.java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class HospitalSystem {
    
     // Data Storage
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static String[][] wardBeds = new String[4][5]; // 4x5 layout = 20 beds
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeWard();
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: registerPatient(); break;
                case 2: searchPatient(); break;
                case 3: updatePatient(); break;
                case 4: deletePatient(); break;
                case 5: allocateBed(); break;
                case 6: releaseBed(); break;
                case 7: displayAllPatients(); break;
                case 8: displayWardReport(); break;
                case 0: running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
        System.out.println("System exiting...");
    }

    // --- Menu ---
    private static void printMenu() {
        System.out.println("\n==================================");
        System.out.println("  HOSPITAL PATIENT ADMISSION SYSTEM");
        System.out.println("==================================");
        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient Details");
        System.out.println("4. Delete Patient");
        System.out.println("5. Allocate Bed (Inpatient Only)");
        System.out.println("6. Release Bed (Discharge)");
        System.out.println("7. Display All Patients (Sorted)");
        System.out.println("8. Display Ward Occupancy Report");
        System.out.println("0. Exit");
        System.out.println("==================================");
    }

    // --- Feature 1: Patient Management ---
    private static void registerPatient() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        
        // Validation: Prevent duplicate IDs
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                System.out.println("ERROR: Patient ID already exists.");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Surname: ");
        String surname = scanner.nextLine();
        System.out.print("Enter Category (1-Inpatient, 2-Outpatient, 3-Emergency): ");
        int catChoice = scanner.nextInt();
        scanner.nextLine();

        PatientCategory cat;
        switch(catChoice) {
            case 1: cat = PatientCategory.INPATIENT; break;
            case 2: cat = PatientCategory.OUTPATIENT; break;
            case 3: cat = PatientCategory.EMERGENCY; break;
            default: cat = PatientCategory.OUTPATIENT; break;
        }

        Patient newPatient;
        if (cat == PatientCategory.INPATIENT) {
            // Inpatients require extra data, but we will allocate bed later
            newPatient = new Inpatient(id, name, surname, 0, 0); 
        } else {
            newPatient = new Patient(id, name, surname, cat);
        }
        
        patients.add(newPatient);
        System.out.println("Patient registered successfully.");
    }

    private static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        String id = scanner.nextLine();
        boolean found = false;
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                p.displayDetails();
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Patient not found.");
    }

    private static void updatePatient() {
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine();
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                System.out.print("Enter new Name: ");
                p.setName(scanner.nextLine());
                System.out.print("Enter new Surname: ");
                p.setSurname(scanner.nextLine());
                System.out.println("Patient updated.");
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    private static void deletePatient() {
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine();
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getPatientId().equalsIgnoreCase(id)) {
                // If inpatient, we must free their bed
                if (patients.get(i) instanceof Inpatient) {
                    Inpatient ip = (Inpatient) patients.get(i);
                    releaseBedFromArray(ip.getWardNumber()-1, ip.getBedNumber()-1);
                }
                patients.remove(i);
                System.out.println("Patient deleted.");
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    // --- Feature 2: Bed Management ---
    private static void initializeWard() {
        // 1 = available, 0 = occupied. We store the Patient ID if occupied.
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                wardBeds[i][j] = "Available";
            }
        }
    }

    private static void allocateBed() {
        System.out.print("Enter Patient ID to allocate bed (must be Inpatient): ");
        String id = scanner.nextLine();
        
        Patient foundPatient = null;
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                foundPatient = p;
                break;
            }
        }

        if (foundPatient == null) {
            System.out.println("Patient not found.");
            return;
        }

        if (!(foundPatient instanceof Inpatient)) {
            System.out.println("Error: Only Inpatients can be allocated a hospital bed.");
            return;
        }

        // Check if they already have a bed
        Inpatient ip = (Inpatient) foundPatient;
        if (ip.getBedNumber() != 0) {
            System.out.println("Patient already has an allocated bed.");
            return;
        }

        // Find an available bed using nested loops
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (wardBeds[i][j].equals("Available")) {
                    // Allocate
                    wardBeds[i][j] = ip.getPatientId();
                    ip.setWardNumber(i + 1); // 1-based index for printing
                    ip.setBedNumber(j + 1);
                    System.out.println("Bed allocated: Ward " + (i+1) + ", Bed " + (j+1));
                    return;
                }
            }
        }
        System.out.println("Error: No available beds.");
    }

    private static void releaseBed() {
        System.out.print("Enter Patient ID to discharge: ");
        String id = scanner.nextLine();
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                if (p instanceof Inpatient) {
                    Inpatient ip = (Inpatient) p;
                    if (ip.getBedNumber() == 0) {
                        System.out.println("This inpatient has no allocated bed.");
                        return;
                    }
                    releaseBedFromArray(ip.getWardNumber()-1, ip.getBedNumber()-1);
                    ip.setWardNumber(0);
                    ip.setBedNumber(0);
                    System.out.println("Bed released.");
                    return;
                } else {
                    System.out.println("Patient is not an inpatient, no bed to release.");
                    return;
                }
            }
        }
        System.out.println("Patient not found.");
    }

    // Helper method to clear array slot
    private static void releaseBedFromArray(int row, int col) {
        wardBeds[row][col] = "Available";
    }

    // --- Feature 3: Reports ---
    private static void displayAllPatients() {
        // Feature 3 - Sorting & Data Processing using a custom comparator
        System.out.println("\n--- SORTED PATIENT LIST ---");
        
        // Sort by Surname using Comparator
        Collections.sort(patients, new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                return p1.getSurname().compareToIgnoreCase(p2.getSurname());
            }
        });

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
        } else {
            for (Patient p : patients) {
                p.displayDetails();
                System.out.println("---------------------------");
            }
        }
    }

    private static void displayWardReport() {
        int occupiedBeds = 0;
        int totalBeds = 20;

        System.out.println("\n--- WARD BED OCCUPANCY ---");
        System.out.println("Ward Layout:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("%-15s ", "B" + ((i*5)+j+1) + ":" + wardBeds[i][j]); 
                if (!wardBeds[i][j].equals("Available")) occupiedBeds++;
            }
            System.out.println();
        }

        System.out.println("\n--- STATISTICS ---");
        System.out.println("Total Patients Registered: " + patients.size());
        System.out.println("Total Occupied Beds: " + occupiedBeds);
        System.out.println("Total Available Beds: " + (totalBeds - occupiedBeds));
        double percentage = (double) occupiedBeds / totalBeds * 100;
        System.out.printf("Ward Occupancy Percentage: %.2f%%\n", percentage);
    }
}
