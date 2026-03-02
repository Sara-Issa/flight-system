/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author user
 */
public class TravelPlan extends Payment {

    private String travelPlanId;
    private Passenger passenger;
    private List<Flight> flightsDetails;
    private double totalPrice;

    // Constructor to initialize TravelPlan attributes 
    public TravelPlan(String travelPlanId, Passenger passenger, List<Flight> flightsDetails, double totalPrice, String paymentId, String paymentMethod, double amount, String paymentDate, String status) {
        super(paymentId, paymentMethod, amount, paymentDate, status);
        this.travelPlanId = travelPlanId;
        this.passenger = passenger;
        // if the value in flight details is null then initialize the array list empty
        // else assighn flightDetails to this.flightDetails
        // is to ensure that this.flightsDetails is always initialized and to avoid Exception Error!
        this.flightsDetails = flightsDetails != null ? flightsDetails : new ArrayList<>();
        this.totalPrice = totalPrice;
    }

    // Method to add a flight to the travel plan
    public void addFlight(Flight flight) {
        flightsDetails.add(flight);
        totalPrice += flight.getFlightPrice();
        System.out.println("Flight added: " + flight.getFlightDetails());
        System.out.println("Total Price: " + totalPrice);
    }

    // Method to remove a flight from the travel plan
    public void removeFlight(Flight flight) {
        if (flightsDetails.remove(flight)) {
            totalPrice -= flight.getFlightPrice();
            System.out.println("Flight removed: " + flight.getFlightDetails());
            System.out.println("Total Price: " + totalPrice);
        } else {
            System.out.println("Flight not found in travel plan.");
        }
    }

    // Method to get details of the travel plan
    public void getTravelPlanDetails() {
        System.out.println("Travel Plan ID: " + travelPlanId);
        System.out.println("Passenger: " + passenger.getUsername());
        System.out.println("Flights:");
        for (Flight flight : flightsDetails) {
            System.out.println(flight.getFlightDetails());
        }
        System.out.println("Total Price: " + totalPrice);
    }

    // Getter and Setter methods
    public String getTravelPlanId() {
        return travelPlanId;
    }

    public void setTravelPlanId(String travelPlanId) {
        this.travelPlanId = travelPlanId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public List<Flight> getFlightsDetails() {
        return flightsDetails;
    }

    public void setFlightsDetails(List<Flight> flightsDetails) {
        this.flightsDetails = flightsDetails;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

}
