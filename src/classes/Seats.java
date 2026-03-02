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
public class Seats {

    private int seatNumber;
    private double price;
    private String className;
    private boolean isBooked;

//    Seats constractor
    public Seats(int seatNumber, double price, String className, boolean isBooked) {
        this.seatNumber = seatNumber;
        this.price = price;
        this.className = className;
        this.isBooked = isBooked;
    }

    public void viewSeatInfo() {
        System.out.println("Seat number: " + this.seatNumber);
        System.out.println("Class: " + this.className);
        System.out.println("Price: " + this.price);
        System.out.println(this.isBooked ? "This seat is not available" : "It's available");
    }

    
    // Seats Getters and Setters
    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean isBooked) {
        this.isBooked = isBooked;
    }

}
