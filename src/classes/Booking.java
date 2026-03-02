/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

import java.time.LocalDate;



public class Booking extends Payment {

    private int bookingId;
    private Flight flight;
    private Passenger passenger;
    private String bookingDate;
    private boolean bookingStatus;
    private Seats selectedSeat;

    // Constructor to initialize Booking attributes
    public Booking(int bookingId, Flight flight, Passenger passenger, String bookingDate, boolean bookingStatus, String paymentId, String paymentMethod, double amount, String paymentDate, String status) {
        super(paymentId, paymentMethod, amount, paymentDate, status);
        this.bookingId = bookingId;
        this.flight = flight;
        this.passenger = passenger;
        
        this.bookingDate = bookingDate;
        this.bookingStatus = bookingStatus;
        this.selectedSeat = null;
    }

    // Method to cancel the booking
    public void cancelBooking() {
        System.out.println("Booking ID: " + bookingId);
        this.bookingStatus = false;
        if (this.selectedSeat != null) {
            // Update seat status to available 
            this.selectedSeat.setBooked(false);
        }
        System.out.println("Booking for passenger " + passenger.getUsername() + " on flight " + flight.getFlightDetails() + " has been canceled.");
    }

    // Method to view booking details
    public void getBookingDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Flight: " + flight.getFlightDetails());
        System.out.println("Passenger: " + passenger.getPassengerDetails());
        if (selectedSeat != null) {
            System.out.println("Seat Number: " + selectedSeat.getSeatNumber());
        }
        System.out.println("Booking Date: " + bookingDate);
        System.out.println("Status: " + (bookingStatus ? "Active" : "Inactive"));
        System.out.println(super.getPaymentDetails());
    }

    // Getter and Setter methods
    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public boolean isBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(boolean bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public Seats getSelectedSeat() {
        return selectedSeat;
    }

    public void setSelectedSeat(Seats selectedSeat) {
        this.selectedSeat = selectedSeat;
    }
    
    

}
