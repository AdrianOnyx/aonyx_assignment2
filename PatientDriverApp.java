package aonyx_assignment2;

/*
 * Class: CMSC203 CRN 21379
 * Instructor: Professor Khandan Monshi
 * Description: Driver class for Patient and Procedure
 * Due: 10/02/2025
 * Platform/compiler: Eclipse jdk22
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
 * Print your Name here: Adrian Onyx 
 */

import java.util.Scanner;

public class PatientDriverApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Patient data 
        System.out.print("Enter first name: ");
        String first = sc.nextLine();
        System.out.print("Enter middle name: ");
        String middle = sc.nextLine();
        System.out.print("Enter last name: ");
        String last = sc.nextLine();
        System.out.print("Enter street address: ");
        String address = sc.nextLine();
        System.out.print("Enter city: ");
        String city = sc.nextLine();
        System.out.print("Enter state: ");
        String state = sc.nextLine();
        System.out.print("Enter zip: ");
        String zip = sc.nextLine();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter emergency contact name: ");
        String emergencyName = sc.nextLine();
        System.out.print("Enter emergency contact phone: ");
        String emergencyPhone = sc.nextLine();

        Patient patient = new Patient(first, middle, last, address, city, state, zip, phone, emergencyName, emergencyPhone);

        // Create Procedures
        Procedure procedure1 = new Procedure(); 
        procedure1.setName("Procedure : Physical Exam");
        procedure1.setDate("ProcedureDate = 10/2/2025");
        procedure1.setPractitioner("Practitioner = Dr Irvine");
        procedure1.setCharges(3250);

        Procedure procedure2 = new Procedure("Procedure : X-ray", "ProcedureDate = 10/2/2015"); 
        procedure2.setPractitioner("Practitioner = Dr Jamison");
        procedure2.setCharges(5500.43);

        Procedure procedure3 = new Procedure("Procedure : Blood Test ", "ProcedureDate = 10/2/2025", "Practitioner = Dr. Smith", 1400.75); 
        
        // Display Data
        displayPatient(patient);
        displayProcedure(procedure1);
        displayProcedure(procedure2);
        displayProcedure(procedure3);

        double total = calculateTotalCharges(procedure1, procedure2, procedure3);
        System.out.printf("Total Charges: $%,.2f\n", total);

        System.out.println("\nStudent name : Adrian Onyx \nMC# M21132544 \nDue Date : 10/2/25");
        sc.close(); 
    }

    public static void displayPatient(Patient p) {
        System.out.println("\n--- Patient Info ---");
        System.out.println("Name: " + p.buildFullName());
        System.out.println("Address: " + p.buildAddress());
        System.out.println("Phone: " + p.getPhone());
        System.out.println("Emergency Contact: " + p.buildEmergencyContact() + "\n\n\n");
    }

    public static void displayProcedure(Procedure pr) {
        System.out.println(pr.getName() + "\n" + pr.getDate() + "\n" +
                           pr.getPractitioner() + "\n$" +
                           String.format("%.2f", pr.getCharges())+ "\n\n");
    }

    public static double calculateTotalCharges(Procedure p1, Procedure p2, Procedure p3) {
        return p1.getCharges() + p2.getCharges() + p3.getCharges();
    }
    
}
