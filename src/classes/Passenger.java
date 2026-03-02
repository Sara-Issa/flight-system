/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

/**
 *
 * @author user
 */
public class Passenger extends User {

    private String passengerId;
    private String phone;
    private String passportNumber;
    private boolean status;

    public Passenger(int userId, String passengerId, String username, String email, String password,  String phone, String passportNumber, boolean status ) {
        super(userId, email, username, password);
        this.passengerId = passengerId;
        this.phone = phone;
        this.passportNumber = passportNumber;
        this.status = status;
    }

//   method to view passenger information 
    public void viewPassengerInfo() {
        System.out.println("Passenger ID: " + this.passengerId);
        System.out.println("Passenger Name: " + this.getUsername());
        System.out.println("Passenger Email: " + this.getEmail());
        System.out.println("Passport Number: " + this.passportNumber);
        System.out.println("Passenger Phone Number: " + this.phone);
        System.out.println(this.status ? "Active Passenger" : "Inactive Passenger");
    }

    // Method to get passenger details
    public String getPassengerDetails() {
        return passengerId + ", passenger name " + this.getUsername() + ", phone " + phone + ", email " + this.getEmail() + ".";
    }
    
    // Getter and Setter methods
    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;

    }
}
