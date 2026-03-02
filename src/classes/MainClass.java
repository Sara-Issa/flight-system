/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author user
 */
public class MainClass {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Create ArrayLists for Objects
        ArrayList<Admin> admins = new ArrayList<>();
        ArrayList<Passenger> passengers = new ArrayList<>();
        ArrayList<Flight> flights = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();
        ArrayList<TravelPlan> travelPlans = new ArrayList<>();
        ArrayList<Feedback> feedbacks = new ArrayList<>();

        while (true) {
            // Ask the user to choose whether to register an Admin or a Passenger or exit
            System.out.println("Hello!, Welocom to the system, how can I help you?");
            System.out.println("1: Admin");
            System.out.println("2: Passenger");
            System.out.println("0: Exit system");
            System.out.print("choose: ");
            int choice = readInt("");

            if (choice == 1) {
                // admin
                while (true) {
                    System.out.println("1: Register");
                    System.out.println("2: Login");
                    System.out.println("0: Go Back");
                    System.out.print("choose: ");
                    int choice1 = readInt("");

                    if (choice1 == 1) {
                        //admin register
                        System.out.println("Register Admin:");
                        Admin newAdmin = new Admin(
                                readInt("Enter Admin User ID:"),
                                readString("Enter Admin ID:"),
                                readString("Enter Admin Username:"),
                                readString("Enter Admin Email:"),
                                readString("Enter Admin Password:"),
                                readString("Enter Admin Title:"));
                        admins.add(newAdmin);

                        //Admin registered and logged in automatically.
                        newAdmin.login(newAdmin.getUsername(), newAdmin.getPassword());

                        
                        while (true) {
                            System.out.println("1: Create Flight");
                            System.out.println("2: View Flights");
                            System.out.println("0: Logout");
                            System.out.print("choose: ");
                            int choice2 = readInt("");

                            if (choice2 == 1) {
                                //Create a Flight
                                System.out.println("Enter details for Flight:");
                                Flight flight = new Flight(
                                        readString("Enter Flight ID:"),
                                        readString("Enter Airline:"),
                                        readString("Enter From Destination:"),
                                        readString("Enter To Destination:"),
                                        readString("Enter Departure Time:"),
                                        readString("Enter Arrival Time:"),
                                        readInt("Enter Seats Available:"),
                                        readDouble("Enter Flight Price:"),
                                        readDouble("Enter Duration:")
                                );

                                // Add seats to the flight based on the number of available seats
                                int seatsAvailable = flight.getSeatsAvailable();
                                for (int i = 0; i < seatsAvailable; i++) {
                                    System.out.println("Enter details for Seat " + (i + 1) + ":");
                                    Seats seat = new Seats(
                                            readInt("Enter Seat Number:"),
                                            readDouble("Enter Seat Price:"),
                                            readString("Enter Class Name:"),
                                            readBoolean("Is the Seat Booked? (true/false):")
                                    );
                                    // add each seat info in the seat array in the flight it belongs to
                                    flight.addSeat(seat);
                                }

                                flights.add(flight);

                            } else if (choice2 == 2) {
                                //View Flights
                                if (!flights.isEmpty()) {
                                    for (Flight f : flights) {
                                        System.out.println("Flight details: " + f.getFlightDetails());
                                        System.out.println("Seats available: " + f.getSeatsAvailable());

                                        // Display seat details for each flight
                                        for (Seats seat : f.getSeats()) {
                                            seat.viewSeatInfo();
                                        }
                                    }
                                } else {
                                    System.out.println("There is no flight to view");
                                }

                            } else if (choice2 == 0) {
                                // login out
                                newAdmin.logout();
                                System.out.println("Login out...");
                                break;
                            } else {
                                System.out.println("Invalid input. Please choose a number from the list.");
                            }
                        }
                    } else if (choice1 == 2) {
                        //admin login
                        for (Admin admin : admins) {
                            while (admin.getIsLoggedIn() == false) {
                                admin.login(
                                        readString("Enter Admin Username:"),
                                        readString("Enter Admin Password:")
                                );
                            }
                            
                           

                            while (true) {
                                System.out.println("1: Create Flight");
                                System.out.println("2: View Flights");
                                System.out.println("0: Logout");
                                System.out.print("choose: ");
                                int choice2 = readInt("");

                                if (choice2 == 1) {
                                    //Create a Flight
                                    System.out.println("Enter details for Flight:");
                                    Flight flight = new Flight(
                                            readString("Enter Flight ID:"),
                                            readString("Enter Airline:"),
                                            readString("Enter From Destination:"),
                                            readString("Enter To Destination:"),
                                            readString("Enter Departure Time:"),
                                            readString("Enter Arrival Time:"),
                                            readInt("Enter Seats Available:"),
                                            readDouble("Enter Flight Price:"),
                                            readDouble("Enter Duration:")
                                    );

                                    // Add seats to the flight based on the number of available seats
                                    int seatsAvailable = flight.getSeatsAvailable();
                                    for (int i = 0; i < seatsAvailable; i++) {
                                        System.out.println("Enter details for Seat " + (i + 1) + ":");
                                        Seats seat = new Seats(
                                                readInt("Enter Seat Number:"),
                                                readDouble("Enter Seat Price:"),
                                                readString("Enter Class Name:"),
                                                readBoolean("Is the Seat Booked? (true/false):")
                                        );
                                        // add each seat info in the seat array in the flight it belongs to
                                        flight.addSeat(seat);
                                    }

                                    flights.add(flight);
                                } else if (choice2 == 2) {
                                    //View Flights
                                    if (!flights.isEmpty()) {
                                        for (Flight f : flights) {
                                            System.out.println("Flight details: " + f.getFlightDetails());
                                            System.out.println("Seats available: " + f.getSeatsAvailable());

                                            // Display seat details for each flight
                                            for (Seats seat : f.getSeats()) {
                                                seat.viewSeatInfo();
                                            }
                                        }
                                    } else {
                                        System.out.println("There is no flight to view");
                                    }

                                } else if (choice2 == 0) {
                                    // Login out
                                    admin.logout();
                                    System.out.println("Login out...");
                                    break;
                                } else {
                                    System.out.println("Invalid input. Please choose a number from the list.");
                                }
                            }

                        }
                    } else if (choice1 == 0) {
                        // going back
                        System.out.println("Going back...");
                        break;
                    } else {
                        System.out.println("Invalid input. Please choose a number from the list.");
                    }
                }

            } else if (choice == 2) {
                // passenger
                while (true) {
                    System.out.println("1: Register");
                    System.out.println("2: Login");
                    System.out.println("0: Go Back");
                    System.out.print("choose: ");
                    int choice1 = readInt("");

                    if (choice1 == 1) {
                        //passenger register
                        System.out.println("Enter details for Passenger:");
                        Passenger newPassenger = new Passenger(
                                readInt("Enter Passenger User ID:"),
                                readString("Enter Passenger ID:"),
                                readString("Enter Passenger Username:"),
                                readString("Enter Passenger Email:"),
                                readString("Enter Passenger Password:"),
                                readString("Enter Passenger Phone:"),
                                readString("Enter Passenger Passport Number:"),
                                readBoolean("Is the Passenger Active? (true/false):")
                        );

                        passengers.add(newPassenger);

                        for (Passenger passenger : passengers) {
                            passenger.getPassengerDetails();
                        }
                        
                        
                        //Passenger registered and logged in automatically.
                        newPassenger.login(newPassenger.getUsername(), newPassenger.getPassword());

                        while (true) {
                            System.out.println("1: Booking");
                            System.out.println("2: Travel Plan");
                            System.out.println("3: Feedback");
                            System.out.println("0: Logout");
                            System.out.print("choose: ");
                            int choice2 = readInt("");

                            if (choice2 == 1) {
                                //Booking
                                while (true) {
                                    System.out.println("1: Create Booking");
                                    System.out.println("2: View Booking");
                                    System.out.println("3: Cancel Booking");
                                    System.out.println("0: Go back");
                                    System.out.print("choose: ");
                                    int choice3 = readInt("");

                                    if (choice3 == 1) {
                                        // create booking
                                        System.out.println("Enter details for Booking:");

                                        // check if passenger and  flight array is empty if not create booking
                                        if (passengers.isEmpty() || flights.isEmpty()) {
                                            System.out.println("No passengers or flights available to create a booking.");
                                        } else {
                                            // Display available passengers
                                            System.out.println("Available Passengers:");
                                            for (int i = 0; i < passengers.size(); i++) {
                                                System.out.println((i + 1) + ". " + passengers.get(i).getUsername());
                                            }
                                            int passengerIndex = readInt("Select a passenger by number:") - 1;
                                            Passenger passengerBooking = passengers.get(passengerIndex);

                                            // Display available flights
                                            System.out.println("Available Flights:");
                                            for (int i = 0; i < flights.size(); i++) {
                                                System.out.println((i + 1) + ". " + flights.get(i).getFlightDetails());
                                            }
                                            int flightIndex = readInt("Select a flight by number:") - 1;
                                            Flight flightBooking = flights.get(flightIndex);

                                            // Display available seats and select one
                                            System.out.println("Available Seats:");
                                            for (Seats seat : flightBooking.getSeats()) {
                                                if (!seat.isBooked()) {
                                                    System.out.println("Seat Number: " + seat.getSeatNumber() + ", Class: " + seat.getClassName() + ", Price: " + seat.getPrice());
                                                }
                                            }

                                            // User will enter the seat they selected
                                            // User will enter the seat they selected 
                                            Seats selectedSeat = null;
                                            while (selectedSeat == null) {
                                                int seatNumber = readInt("Enter the seat number you want to book:");
                                                for (Seats seat : flightBooking.getSeats()) {
                                                    if (seat.getSeatNumber() == seatNumber && !seat.isBooked()) {
                                                        selectedSeat = seat;
                                                        break;
                                                    }
                                                }
                                                if (selectedSeat == null) {
                                                    System.out.println("Seat not available or already booked. Booking failed.");
                                                }
                                            }

                                            // Now call the booking constructor and create a booking 
                                            Booking booking = new Booking(
                                                    readInt("Enter Booking ID:"),
                                                    flightBooking,
                                                    passengerBooking,
                                                    readString("Enter Booking Date:"),
                                                    true,
                                                    readString("Enter Payment ID:"),
                                                    readString("Enter Payment Method:"),
                                                    flightBooking.getFlightPrice() + selectedSeat.getPrice(),
                                                    readString("Enter Payment Date:"),
                                                    "Processed");

                                            // Update seat status to booked 
                                            booking.setSelectedSeat(selectedSeat);
                                            selectedSeat.setBooked(true);
                                            bookings.add(booking);
                                            System.out.println("Booking created successfully.");

                                        }
                                    } else if (choice3 == 2) {
                                        // view booking
                                        if (!bookings.isEmpty()) {
                                            for (Booking booking : bookings) {
                                                booking.getBookingDetails();
                                            }
                                        } else {
                                            System.out.println("there is no booking to view");
                                        }
                                    } else if (choice3 == 3) {
                                        // cancel booking
                                        System.out.println("Select a booking to cancel:");
                                        if (bookings.isEmpty()) {
                                            System.out.println("No bookings available to cancel.");
                                        } else {

                                            // Display available bookings
                                            for (int i = 0; i < bookings.size(); i++) {
                                                System.out.println((i + 1) + ". Booking ID: " + bookings.get(i).getBookingId() + ", Flight: " + bookings.get(i).getFlight().getFlightDetails() + ", Passenger: " + bookings.get(i).getPassenger().getUsername());
                                            }

                                            int bookingIndex = readInt("Select a booking by number:") - 1;
                                            if (bookingIndex >= 0 && bookingIndex < bookings.size()) {
                                                Booking bookingCancel = bookings.get(bookingIndex);
                                                bookingCancel.cancelBooking();
                                            }
                                            // Remove the booking from the list after cancellation
                                            bookings.remove(bookingIndex);
                                        }

                                    } else if (choice3 == 0) {
                                        // go back
                                        System.out.println("Going back...");
                                        break;
                                    } else {
                                        System.out.println("Invalid input. Please choose a number from the list.");
                                    }
                                }

                            } else if (choice2 == 2) {
                                //Travel Plan
                                while (true) {
                                    System.out.println("1: Create Travel Plan");
                                    System.out.println("2: Add Flight to Existing Plan");
                                    System.out.println("3: Remove Flight from Existing Plan");
                                    System.out.println("4: View Travel Plan");
                                    System.out.println("0: Go back");
                                    System.out.print("choose: ");
                                    int choice4 = readInt("");

                                    if (choice4 == 1) {
                                        //create travel

                                        // Check if there are any passengers or flights available 
                                        if (passengers.isEmpty() || flights.isEmpty()) {
                                            System.out.println("No passengers or flights available to create a travel plan.");
                                        } else {

                                            // Display available passengers 
                                            System.out.println("Available Passengers:");
                                            for (int i = 0; i < passengers.size(); i++) {
                                                System.out.println((i + 1) + ". " + passengers.get(i).getUsername());
                                            }
                                            int passengerIndex = readInt("Select a passenger by number:") - 1;
                                            Passenger selectedPassenger = passengers.get(passengerIndex);

                                            // List to hold selected flights and total price calculation 
                                            List<Flight> travelPlanFlights = new ArrayList<>();
                                            double travelPlanTotalPrice = 0;

                                            // Add flights to the travel plan 
                                            // Display available flights 
                                            System.out.println("Available Flights:");
                                            for (int i = 0; i < flights.size(); i++) {
                                                System.out.println((i + 1) + ". " + flights.get(i).getFlightDetails());
                                            }

                                            while (true) {
                                                int flightIndex = readInt("Select a flight by number (or enter 0 to finish):") - 1;

                                                // Exit loop if 0 is entered 
                                                if (flightIndex == -1) {
                                                    break;
                                                } else if (flightIndex >= 0 && flightIndex < flights.size()) {
                                                    Flight selectedFlight = flights.get(flightIndex);
                                                    if (travelPlanFlights.contains(selectedFlight)) {
                                                        System.out.println("Sorry: Flight already is in the Travel plan");
                                                    } else {
                                                        travelPlanFlights.add(selectedFlight);
                                                        travelPlanTotalPrice = travelPlanTotalPrice + selectedFlight.getFlightPrice();
                                                    }
                                                } else {
                                                    System.out.println("Invalid flight selection. Please try again.");
                                                }
                                            }

                                            // Create and add the travel plan 
                                            TravelPlan travelPlan = new TravelPlan(
                                                    readString("Enter Travel Plan ID:"),
                                                    selectedPassenger,
                                                    travelPlanFlights,
                                                    travelPlanTotalPrice,
                                                    readString("Enter Payment ID:"),
                                                    readString("Enter Payment Method:"),
                                                    travelPlanTotalPrice,
                                                    readString("Enter Payment Date:"),
                                                    "Pending");
                                            travelPlans.add(travelPlan);
                                        }
                                    } else if (choice4 == 2) {
                                        //add flight to existing plan

                                        // Check if there are any travel plans available 
                                        if (travelPlans.isEmpty()) {
                                            System.out.println("No Travel Plans available to add flights to.");
                                        } else {

                                            // Display available travel plans 
                                            System.out.println("Select a Travel Plan to add flights to:");
                                            for (int i = 0; i < travelPlans.size(); i++) {
                                                System.out.println((i + 1) + ". Travel Plan ID: " + travelPlans.get(i).getTravelPlanId());
                                            }
                                            int travelPlanIndex = readInt("Select a travel plan by number:") - 1;
                                            TravelPlan selectedTravelPlan = travelPlans.get(travelPlanIndex);

                                            // Display available flights 
                                            System.out.println("Available Flights:");
                                            for (int i = 0; i < flights.size(); i++) {
                                                System.out.println((i + 1) + ". " + flights.get(i).getFlightDetails());
                                            }

                                            while (true) {
                                                int flightIndex = readInt("Select a flight by number:") - 1;
                                                if (flightIndex >= 0 && flightIndex < flights.size()) {
                                                    Flight selectedFlight = flights.get(flightIndex);
                                                    // Check if the flight already exists in the travel plan
                                                    if (selectedTravelPlan.getFlightsDetails().contains(selectedFlight)) {
                                                        System.out.println("Sorry: Flight already is in the Travel plan");
                                                    } else {
                                                        selectedTravelPlan.addFlight(selectedFlight);
                                                    }

                                                } else {
                                                    System.out.println("Invalid flight selection.");
                                                }
                                            }
                                        }
                                    } else if (choice4 == 3) {
                                        //Remove Flight from Existing Plan

                                        // Check if there are any travel plans available 
                                        if (travelPlans.isEmpty()) {
                                            System.out.println("No Travel Plans available to remove flights from.");
                                        } else {

                                            // Display available travel plans 
                                            System.out.println("Select a Travel Plan to remove flights from:");
                                            for (int i = 0; i < travelPlans.size(); i++) {
                                                System.out.println((i + 1) + ". Travel Plan ID: " + travelPlans.get(i).getTravelPlanId());
                                            }
                                            int travelPlanIndex = readInt("Select a travel plan by number:") - 1;
                                            TravelPlan selectedTravelPlan = travelPlans.get(travelPlanIndex);

                                            // Display flights in the selected travel plan 
                                            System.out.println("Flights in the Travel Plan:");
                                            for (int i = 0; i < selectedTravelPlan.getFlightsDetails().size(); i++) {
                                                Flight flight = selectedTravelPlan.getFlightsDetails().get(i);
                                                System.out.println((i + 1) + ". " + flight.getFlightDetails());
                                            }

                                            int flightIndex = readInt("Select a flight to remove by number:") - 1;
                                            if (flightIndex >= 0 && flightIndex < selectedTravelPlan.getFlightsDetails().size()) {
                                                Flight selectedFlight = selectedTravelPlan.getFlightsDetails().get(flightIndex);
                                                selectedTravelPlan.removeFlight(selectedFlight);
                                            } else {
                                                System.out.println("Invalid flight selection.");
                                            }
                                        }
                                    } else if (choice4 == 4) {
                                        //View Travel Plan
                                        if (!travelPlans.isEmpty()) {
                                            for (TravelPlan travelPlan : travelPlans) {
                                                travelPlan.getTravelPlanDetails();
                                            }
                                        } else {
                                            System.out.println("No Travel Plans to View");
                                        }
                                    } else if (choice4 == 0) {
                                        // go back
                                        System.out.println("Going back...");
                                        break;
                                    } else {
                                        System.out.println("Invalid input. Please choose a number from the list.");
                                    }
                                }
                            } else if (choice2 == 3) {
                                // Feedback
                                while (true) {
                                    System.out.println("1: Create Feedback");
                                    System.out.println("2: View Feedbacks");
                                    System.out.println("0: Go back");
                                    System.out.print("choose: ");
                                    int choice4 = readInt("");

                                    if (choice4 == 1) {
                                        // create feedback
                                        if (passengers.isEmpty() || flights.isEmpty()) {
                                            System.out.println("No passengers or flights available to submit feedback.");
                                        } else {
                                            // Display available passengers 
                                            System.out.println("Available Passengers:");
                                            for (int i = 0; i < passengers.size(); i++) {
                                                System.out.println((i + 1) + ". " + passengers.get(i).getUsername());
                                            }
                                            int passengerIndexFeedBack = readInt("Select a passenger by number:") - 1;
                                            Passenger passengerFeedBack = passengers.get(passengerIndexFeedBack);

                                            // Display available flights 
                                            System.out.println("Available Flights:");
                                            for (int i = 0; i < flights.size(); i++) {
                                                System.out.println((i + 1) + ". " + flights.get(i).getFlightDetails());
                                            }
                                            int flightIndexFeedBack = readInt("Select a flight by number:") - 1;
                                            Flight flightForFeedback = flights.get(flightIndexFeedBack);

                                            // Submit feedback 
                                            Feedback feedback = new Feedback(
                                                    readString("Enter Feedback ID:"),
                                                    passengerFeedBack,
                                                    flightForFeedback,
                                                    readString("Enter your feedback message:"),
                                                    readDouble("Enter your rating (1-5):"));

                                            feedbacks.add(feedback);
                                        }
                                    } else if (choice4 == 2) {
                                        // view Feedback
                                        if (!feedbacks.isEmpty()) {
                                            for (Feedback feedbackList : feedbacks) {
                                                feedbackList.getFeedbackDetails();
                                            }
                                        } else {
                                            System.out.println("No Feedback to View");
                                        }
                                    } else if (choice4 == 0) {
                                        //go back
                                        System.out.println("Going back...");
                                        break;
                                    } else {
                                        System.out.println("Invalid input. Please choose a number from the list.");
                                    }
                                }
                            } else if (choice2 == 0) {
                                // Login Out
                                newPassenger.logout();
                                System.out.println("Login out...");
                                break;
                            } else {
                                System.out.println("Invalid input. Please choose a number from the list.");
                            }
                        }

                    } else if (choice1 == 2) {
                        //passenger login
                        for (Passenger passenger : passengers) {
                            while (passenger.getIsLoggedIn() == false) {
                                passenger.login(
                                        readString("Enter Passenger Username:"),
                                        readString("Enter Passenger Password:")
                                );
                            }
                            while (true) {
                                System.out.println("1: Booking");
                                System.out.println("2: Travel Plan");
                                System.out.println("3: Feedback");
                                System.out.println("0: Logout");
                                System.out.print("choose: ");
                                int choice3 = readInt("");

                                if (choice3 == 1) {
                                    //Booking

                                    while (true) {
                                        System.out.println("1: Create Booking");
                                        System.out.println("2: View Booking");
                                        System.out.println("3: Cancel Booking");
                                        System.out.println("0: Go back");
                                        System.out.print("choose: ");
                                        int choice4 = readInt("");

                                        if (choice4 == 1) {
                                            // create booking
                                            System.out.println("Enter details for Booking:");

                                            // check if passenger and  flight array is empty if not create booking
                                            if (passengers.isEmpty() || flights.isEmpty()) {
                                                System.out.println("No passengers or flights available to create a booking.");
                                            } else {
                                                // Display available passengers
                                                System.out.println("Available Passengers:");
                                                for (int i = 0; i < passengers.size(); i++) {
                                                    System.out.println((i + 1) + ". " + passengers.get(i).getUsername());
                                                }
                                                int passengerIndex = readInt("Select a passenger by number:") - 1;
                                                Passenger passengerBooking = passengers.get(passengerIndex);

                                                // Display available flights
                                                System.out.println("Available Flights:");
                                                for (int i = 0; i < flights.size(); i++) {
                                                    System.out.println((i + 1) + ". " + flights.get(i).getFlightDetails());
                                                }
                                                int flightIndex = readInt("Select a flight by number:") - 1;
                                                Flight flightBooking = flights.get(flightIndex);

                                                // Display available seats and select one
                                                System.out.println("Available Seats:");
                                                for (Seats seat : flightBooking.getSeats()) {
                                                    if (!seat.isBooked()) {
                                                        System.out.println("Seat Number: " + seat.getSeatNumber() + ", Class: " + seat.getClassName() + ", Price: " + seat.getPrice());
                                                    }
                                                }

                                                // User will enter the seat they selected
                                                // User will enter the seat they selected 
                                                Seats selectedSeat = null;
                                                while (selectedSeat == null) {
                                                    int seatNumber = readInt("Enter the seat number you want to book:");
                                                    for (Seats seat : flightBooking.getSeats()) {
                                                        if (seat.getSeatNumber() == seatNumber && !seat.isBooked()) {
                                                            selectedSeat = seat;
                                                            break;
                                                        }
                                                    }
                                                    if (selectedSeat == null) {
                                                        System.out.println("Seat not available or already booked. Booking failed.");
                                                    }
                                                }

                                                // Now call the booking constructor and create a booking 
                                                Booking booking = new Booking(
                                                        readInt("Enter Booking ID:"),
                                                        flightBooking,
                                                        passengerBooking,
                                                        readString("Enter Booking Date:"),
                                                        true,
                                                        readString("Enter Payment ID:"),
                                                        readString("Enter Payment Method:"),
                                                        flightBooking.getFlightPrice() + selectedSeat.getPrice(),
                                                        readString("Enter Payment Date:"),
                                                        "Processed");

                                                // Update seat status to booked 
                                                booking.setSelectedSeat(selectedSeat);
                                                selectedSeat.setBooked(true);
                                                bookings.add(booking);
                                                System.out.println("Booking created successfully.");

                                            }
                                        } else if (choice4 == 2) {
                                            // view booking
                                            if (!bookings.isEmpty()) {
                                                for (Booking booking : bookings) {
                                                    booking.getBookingDetails();
                                                }
                                            } else {
                                                System.out.println("there is no booking to view");
                                            }
                                        } else if (choice4 == 3) {
                                            // cancel booking
                                            System.out.println("Select a booking to cancel:");
                                            if (bookings.isEmpty()) {
                                                System.out.println("No bookings available to cancel.");
                                            } else {

                                                // Display available bookings
                                                for (int i = 0; i < bookings.size(); i++) {
                                                    System.out.println((i + 1) + ". Booking ID: " + bookings.get(i).getBookingId() + ", Flight: " + bookings.get(i).getFlight().getFlightDetails() + ", Passenger: " + bookings.get(i).getPassenger().getUsername());
                                                }

                                                int bookingIndex = readInt("Select a booking by number:") - 1;
                                                if (bookingIndex >= 0 && bookingIndex < bookings.size()) {
                                                    Booking bookingCancel = bookings.get(bookingIndex);
                                                    bookingCancel.cancelBooking();
                                                }
                                                // Remove the booking from the list after cancellation
                                                bookings.remove(bookingIndex);
                                            }

                                        } else if (choice4 == 0) {
                                            // go back
                                            System.out.println("Going back...");
                                            break;
                                        } else {
                                            System.out.println("Invalid input. Please choose a number from the list.");
                                        }
                                    }
                                } else if (choice3 == 2) {
                                    //Travel Plan
                                    while (true) {
                                        System.out.println("1: Create Travel Plan");
                                        System.out.println("2: Add Flight to Existing Plan");
                                        System.out.println("3: Remove Flight from Existing Plan");
                                        System.out.println("4: View Travel Plan");
                                        System.out.println("0: Go back");
                                        System.out.print("choose: ");
                                        int choice4 = readInt("");

                                        if (choice4 == 1) {
                                            //create travel

                                            // Check if there are any passengers or flights available 
                                            if (passengers.isEmpty() || flights.isEmpty()) {
                                                System.out.println("No passengers or flights available to create a travel plan.");
                                            } else {

                                                // Display available passengers 
                                                System.out.println("Available Passengers:");
                                                for (int i = 0; i < passengers.size(); i++) {
                                                    System.out.println((i + 1) + ". " + passengers.get(i).getUsername());
                                                }
                                                int passengerIndex = readInt("Select a passenger by number:") - 1;
                                                Passenger selectedPassenger = passengers.get(passengerIndex);

                                                // List to hold selected flights and total price calculation 
                                                List<Flight> travelPlanFlights = new ArrayList<>();
                                                double travelPlanTotalPrice = 0;

                                                // Add flights to the travel plan 
                                                // Display available flights 
                                                System.out.println("Available Flights:");
                                                for (int i = 0; i < flights.size(); i++) {
                                                    System.out.println((i + 1) + ". " + flights.get(i).getFlightDetails());
                                                }
                                                while (true) {
                                                    int flightIndex = readInt("Select a flight by number (or enter 0 to finish):") - 1;
                                                    // Exit loop if 0 is entered 
                                                    if (flightIndex == -1) {
                                                        break;
                                                    } else if (flightIndex >= 0 && flightIndex < flights.size()) {
                                                        Flight selectedFlight = flights.get(flightIndex);
                                                        if (travelPlanFlights.contains(selectedFlight)) {
                                                            System.out.println("Sorry: Flight already is in the Travel plan");
                                                        } else {
                                                            travelPlanFlights.add(selectedFlight);
                                                            travelPlanTotalPrice = travelPlanTotalPrice + selectedFlight.getFlightPrice();
                                                        }
                                                    } else {
                                                        System.out.println("Invalid flight selection. Please try again.");
                                                    }
                                                }

                                                // Create and add the travel plan 
                                                TravelPlan travelPlan = new TravelPlan(
                                                        readString("Enter Travel Plan ID:"),
                                                        selectedPassenger,
                                                        travelPlanFlights,
                                                        travelPlanTotalPrice,
                                                        readString("Enter Payment ID:"),
                                                        readString("Enter Payment Method:"),
                                                        travelPlanTotalPrice,
                                                        readString("Enter Payment Date:"),
                                                        "Pending");
                                                travelPlans.add(travelPlan);
                                            }
                                        } else if (choice4 == 2) {
                                            //add flight to existing plan

                                            // Check if there are any travel plans available 
                                            if (travelPlans.isEmpty()) {
                                                System.out.println("No Travel Plans available to add flights to.");
                                            } else {

                                                // Display available travel plans 
                                                System.out.println("Select a Travel Plan to add flights to:");
                                                for (int i = 0; i < travelPlans.size(); i++) {
                                                    System.out.println((i + 1) + ". Travel Plan ID: " + travelPlans.get(i).getTravelPlanId());
                                                }
                                                int travelPlanIndex = readInt("Select a travel plan by number:") - 1;
                                                TravelPlan selectedTravelPlan = travelPlans.get(travelPlanIndex);

                                                // Display available flights 
                                                System.out.println("Available Flights:");
                                                for (int i = 0; i < flights.size(); i++) {
                                                    System.out.println((i + 1) + ". " + flights.get(i).getFlightDetails());
                                                }

                                                while (true) {
                                                    int flightIndex = readInt("Select a flight by number:") - 1;
                                                    if (flightIndex >= 0 && flightIndex < flights.size()) {
                                                        Flight selectedFlight = flights.get(flightIndex);
                                                        // Check if the flight already exists in the travel plan
                                                        if (selectedTravelPlan.getFlightsDetails().contains(selectedFlight)) {
                                                            System.out.println("Sorry: Flight already is in the Travel plan");
                                                        } else {
                                                            selectedTravelPlan.addFlight(selectedFlight);
                                                        }

                                                    } else {
                                                        System.out.println("Invalid flight selection.");
                                                    }
                                                }
                                            }
                                        } else if (choice4 == 3) {
                                            //Remove Flight from Existing Plan

                                            // Check if there are any travel plans available 
                                            if (travelPlans.isEmpty()) {
                                                System.out.println("No Travel Plans available to remove flights from.");
                                            } else {

                                                // Display available travel plans 
                                                System.out.println("Select a Travel Plan to remove flights from:");
                                                for (int i = 0; i < travelPlans.size(); i++) {
                                                    System.out.println((i + 1) + ". Travel Plan ID: " + travelPlans.get(i).getTravelPlanId());
                                                }
                                                int travelPlanIndex = readInt("Select a travel plan by number:") - 1;
                                                TravelPlan selectedTravelPlan = travelPlans.get(travelPlanIndex);

                                                // Display flights in the selected travel plan 
                                                System.out.println("Flights in the Travel Plan:");
                                                for (int i = 0; i < selectedTravelPlan.getFlightsDetails().size(); i++) {
                                                    Flight flight = selectedTravelPlan.getFlightsDetails().get(i);
                                                    System.out.println((i + 1) + ". " + flight.getFlightDetails());
                                                }

                                                int flightIndex = readInt("Select a flight to remove by number:") - 1;
                                                if (flightIndex >= 0 && flightIndex < selectedTravelPlan.getFlightsDetails().size()) {
                                                    Flight selectedFlight = selectedTravelPlan.getFlightsDetails().get(flightIndex);
                                                    selectedTravelPlan.removeFlight(selectedFlight);
                                                } else {
                                                    System.out.println("Invalid flight selection.");
                                                }
                                            }
                                        } else if (choice4 == 4) {
                                            //View Travel Plan
                                            if (!travelPlans.isEmpty()) {
                                                for (TravelPlan travelPlan : travelPlans) {
                                                    travelPlan.getTravelPlanDetails();
                                                }
                                            } else {
                                                System.out.println("No Travel Plans to View");
                                            }
                                        } else if (choice4 == 0) {
                                            // go back
                                            System.out.println("Going back...");
                                            break;
                                        } else {
                                            System.out.println("Invalid input. Please choose a number from the list.");
                                        }
                                    }
                                } else if (choice3 == 3) {
                                    // Feedback
                                    while (true) {
                                        System.out.println("1: Create Feedback");
                                        System.out.println("2: View Feedbacks");
                                        System.out.println("0: Go back");
                                        System.out.print("choose: ");
                                        int choice4 = readInt("");

                                        if (choice4 == 1) {
                                            // create feedback
                                            if (passengers.isEmpty() || flights.isEmpty()) {
                                                System.out.println("No passengers or flights available to submit feedback.");
                                            } else {
                                                // Display available passengers 
                                                System.out.println("Available Passengers:");
                                                for (int i = 0; i < passengers.size(); i++) {
                                                    System.out.println((i + 1) + ". " + passengers.get(i).getUsername());
                                                }
                                                int passengerIndexFeedBack = readInt("Select a passenger by number:") - 1;
                                                Passenger passengerFeedBack = passengers.get(passengerIndexFeedBack);

                                                // Display available flights 
                                                System.out.println("Available Flights:");
                                                for (int i = 0; i < flights.size(); i++) {
                                                    System.out.println((i + 1) + ". " + flights.get(i).getFlightDetails());
                                                }
                                                int flightIndexFeedBack = readInt("Select a flight by number:") - 1;
                                                Flight flightForFeedback = flights.get(flightIndexFeedBack);

                                                // Submit feedback 
                                                Feedback feedback = new Feedback(
                                                        readString("Enter Feedback ID:"),
                                                        passengerFeedBack,
                                                        flightForFeedback,
                                                        readString("Enter your feedback message:"),
                                                        readDouble("Enter your rating (1-5):"));

                                                feedbacks.add(feedback);
                                            }
                                        } else if (choice4 == 2) {
                                            // view Feedback
                                            if (!feedbacks.isEmpty()) {
                                                for (Feedback feedbackList : feedbacks) {
                                                    feedbackList.getFeedbackDetails();
                                                }
                                            } else {
                                                System.out.println("No Feedback to View");
                                            }

                                        } else if (choice4 == 0) {
                                            //go back
                                            System.out.println("Going back...");
                                            break;
                                        } else {
                                            System.out.println("Invalid input. Please choose a number from the list.");
                                        }
                                    }
                                } else if (choice3 == 0) {
                                    // Login Out
                                    passenger.logout();
                                    break;
                                } else {
                                    System.out.println("Invalid input. Please choose a number from the list.");
                                }
                            }
                        }
                    } else if (choice1 == 0) {
                        // going back
                        System.out.println("Going back...");
                        break;
                    } else {
                        System.out.println("Invalid input. Please choose a number from the list.");
                    }
                }
            } else if (choice == 0) {
                // existing the system
                System.out.println("Exiting the program...");
                break;
            } else {
                System.out.println("Invalid input. Please enter '1' for Admin, '2' for Passenger, or '0' to exit.");
            }
        }
    }
    // Methods that run scanners for us

    public static String readString(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        while (input.isEmpty()) {
            System.out.println("Input cannot be empty or whitespace. Please enter a valid input.");
            System.out.print(prompt);
            input = scanner.nextLine().trim();
        }

        return input;
    }

    public static int readInt(String Question_to_out_put) {
        System.out.print(Question_to_out_put);
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (Exception e) {
                System.out.println("Invalid: Please enter a number.");
                scanner.next();
                System.out.print(Question_to_out_put);
            }
        }
    }

    public static double readDouble(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                System.out.print(prompt);
            }
        }
    }

    public static boolean readBoolean(String prompt) {
        System.out.print(prompt);
        while (true) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("true") || input.equalsIgnoreCase("false")) {
                return Boolean.parseBoolean(input);
            } else {
                System.out.println("Invalid: Please enter 'true' or 'false'.");
                System.out.print(prompt);
            }
        }
    }
}
