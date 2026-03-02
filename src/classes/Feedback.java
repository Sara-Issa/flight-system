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
public class Feedback {
    private String feedbackId;
    private Passenger passenger;
    private Flight flight;
    private String message;
    private double rating;

    // Constructor to initialize Feedback attributes
    public Feedback(String feedbackId, Passenger passenger, Flight flight, String message, double rating) {
        this.feedbackId = feedbackId;
        this.passenger = passenger;
        this.flight = flight;
        this.message = message;
        this.rating = rating;
    }

    // Method to get details of the feedback
    public void getFeedbackDetails() {
        System.out.println("Feedback ID: " + feedbackId);
        System.out.println("Passenger: " + passenger.getUsername());
        System.out.println("Flight: " + flight.getFlightDetails());
        System.out.println("Message: " + message);
        System.out.println("Rating: " + rating);
    }

    
    // Getter and Setter methods
    public String getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(String feedbackId) {
        this.feedbackId = feedbackId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

}
