/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

import java.util.ArrayList;

/**
 *
 * @author user
 */
public class Flight {

    private String flightId;
    private String airline;
    private String fromDestination;
    private String toDestination;
    private String departureTime;
    private String arrivalTime;
    private int seatsAvailable;
    private double flightPrice;
    private double duration;
//    we declare the Seats ArrayObjectList
    private ArrayList<Seats> seats;

    // Constructor to initialize Flight attributes
    public Flight(String flightId, String airline, String origin, String destination, String departureTime, String arrivalTime, int seatsAvailable, double flightPrice, double duration) {
        this.flightId = flightId;
        this.airline = airline;
        this.fromDestination = origin;
        this.toDestination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.seatsAvailable = seatsAvailable;
        this.flightPrice = flightPrice;
        this.duration = duration;
//        we initialize seats ArrayObjectList
        this.seats = new ArrayList<>();
    }

    // Method to add seat
    public void addSeat(Seats seat) {
        seats.add(seat);
    }

    // method to book a seat from this flight    
    public void bookSeat(int seatNumber) {
        for (Seats seat : seats) {
            if (seat.getSeatNumber() == seatNumber && !seat.isBooked()) {
                seat.setBooked(true);
                this.seatsAvailable--;
                System.out.println("Seat " + seatNumber + " has been successfully booked.");
                return;
            }
        }
        System.out.println("Seat " + seatNumber + " is either not available or already booked.");
    }

    // Method to get flight details
    public String getFlightDetails() {
        return flightId + ": " + airline + " from " + fromDestination + " to " + toDestination + " (Price: " + flightPrice + ")";
    }

    // Method to update seats available
    public void updateSeatsAvailable(int seats) {
        this.seatsAvailable = seats;
    }

    // Getter and Setter methods
    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public String getAirline() {
        return airline;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public String getFromDestination() {
        return fromDestination;
    }

    public void setFromDestination(String fromDestination) {
        this.fromDestination = fromDestination;
    }

    public String getToDestination() {
        return toDestination;
    }

    public void setToDestination(String toDestination) {
        this.toDestination = toDestination;
    }

    

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public void setSeatsAvailable(int seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }

    public double getFlightPrice() {
        return flightPrice;
    }

    public void setFlightPrice(double flightPrice) {
        this.flightPrice = flightPrice;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public ArrayList<Seats> getSeats() {
        return seats;
    }

    public void setSeats(ArrayList<Seats> seats) {
        this.seats = seats;
    }

}
