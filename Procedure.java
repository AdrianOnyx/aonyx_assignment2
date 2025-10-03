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

public class Procedure {
    private String name;
    private String date;
    private String practitioner;
    private double charges;

    
    public Procedure() 
    {
    	
    }
    
    
    // Constructor for names and dates
    public Procedure(String name, String date) {
        this.name = name;
        this.date = date;
    }

    // Attributes
    public Procedure(String name, String date, String practitioner, double charges) {
        this.name = name;
        this.date = date;
        this.practitioner = practitioner;
        this.charges = charges;
    }

    // Getters & Setters
    public String getName() { 
    	return name; 
    	}
    
    
    public void setName(String name) { 
    	this.name = name; 
    	}
    
    
    public String getDate() { 
    	return date; 
    	}
    
    
    public void setDate(String date) {
    	this.date = date; 
    	}
    
    
    public String getPractitioner() { 
    	return practitioner; 
    	}
    
    
    public void setPractitioner(String practitioner) {
    	this.practitioner = practitioner;
    	}
    
    
    public double getCharges() { 
    	return charges; 
    	}
    
    
    public void setCharges(double charges) {
    	this.charges = charges; 
    	}
    
    
}


