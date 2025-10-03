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
public class Patient {
    private String firstName;
    private String middleName;
    private String lastName;
    private String streetAddress;
    private String city;
    private String state;
    private String zip;
    private String phone;
    private String emergencyName;
    private String emergencyPhone;

    
   

    // Constructor for the names 
    public Patient(String firstName, String middleName, String lastName) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    // Attributes
    public Patient(String firstName, String middleName, String lastName,
                   String streetAddress, String city, String state, String zip,
                   String phone, String emergencyName, String emergencyPhone) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.streetAddress = streetAddress;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phone = phone;
        this.emergencyName = emergencyName;
        this.emergencyPhone = emergencyPhone;
    }

    // Getters & Setters
    public String getFirstName()
    {
    	return firstName; 
    	}
    
    
    public void setFirstName(String firstName) { 
    	this.firstName = firstName; 
    	}
    
    
    public String getMiddleName() {
    	return middleName; 
    	
    }
    
    
    public void setMiddleName(String middleName) {
    	this.middleName = middleName;
    	}
    
    
    public String getLastName() {
    	return lastName; 
    	}
    
    
    public void setLastName(String lastName) {
    	this.lastName = lastName; 
    	}
    
    
    public String getStreetAddress() {
    	return streetAddress; 
    	}
    
    
    public void setStreetAddress(String streetAddress) {
    	this.streetAddress = streetAddress; 
    	}
    
    
    public String getCity() {
    	return city; 
    	}
    
    
    public void setCity(String city) { 
    	this.city = city; 
    	}
    
    
    public String getState() {
return state; 
}
    
    
    public void setState(String state) { 
    	this.state = state;
    	}
    
    
    public String getZip() {
    	return zip; 
    	}
    
    
    public void setZip(String zip) { 
    	this.zip = zip;
}
    
    
    public String getPhone() {
    	return phone;
    	}
    
    
    public void setPhone(String phone) {
    	this.phone = phone;
    	}
    
    
    public String getEmergencyName() {
    	return emergencyName; 
    	}
    
    
    public void setEmergencyName(String emergencyName) {
    	this.emergencyName = emergencyName; 
    	}
    
    
    public String getEmergencyPhone() {
    	return emergencyPhone; 
    	}
    
    
    public void setEmergencyPhone(String emergencyPhone) { 
    	this.emergencyPhone = emergencyPhone; 
    	}

    
    // Build Methods
    public String buildFullName() {
        return firstName + " " + middleName + " " + lastName;
    }

    public String buildAddress() {
        return streetAddress + " " + city + " " + state + " " + zip;
    }

    public String buildEmergencyContact() {
        return emergencyName + " " + emergencyPhone;
    }
}
