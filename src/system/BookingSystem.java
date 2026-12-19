package system;

import models.*;
import files.FileManager;
import java.util.ArrayList;
 // logic for the flight booking system.
 // Uses ArrayLists to store users, flights, and bookings.

public class BookingSystem {
    private ArrayList<User> users;
    private ArrayList<Flight> flights;
    private ArrayList<Booking> bookings;
    private User currentUser;
    private FileManager fileManager;
    private int nextUserId;
    private int nextBookingId;
    private int nextPassengerId;

    public BookingSystem() {
        users = new ArrayList<>();
        flights = new ArrayList<>();
        bookings = new ArrayList<>();
        currentUser = null;
        fileManager = new FileManager();
        nextUserId = 1;
        nextBookingId = 1;
        nextPassengerId = 1;
    }

    // Load data from text files when app starts
    public void loadData() {
        fileManager.loadUsers(users);
        fileManager.loadFlights(flights);
        fileManager.loadBookings(bookings, users, flights);

        // Set next IDs based on existing data
        updateNextIds();
    }

    // Save all data to text files
    public void saveData() {
        fileManager.saveUsers(users);
        fileManager.saveFlights(flights);
        fileManager.saveBookings(bookings);
    }

    private void updateNextIds() {
        for (User user : users) {
            int id = Integer.parseInt(user.getUserId());
            if (id >= nextUserId) {
                nextUserId = id + 1;
            }
        }
        for (Booking booking : bookings) {
            int id = Integer.parseInt(booking.getBookingId());
            if (id >= nextBookingId) {
                nextBookingId = id + 1;
            }
        }
    }

    // Add sample data if files are empty (first run)
    public void addSampleDataIfEmpty() {
        if (users.isEmpty()) {
            users.add(new Customer("1", "nader123", "pass123", "Nader"));
            users.add(new Customer("2", "sara456", "sara789", "Sara"));
            users.add(new Agent("3", "agent01", "agent123", "Ahmed Agent"));
            users.add(new Administrator("4", "admin01", "admin123", "Admin User"));
            nextUserId = 5;
        }

        if (flights.isEmpty()) {
            flights.add(new Flight("MS101", "EgyptAir", "Cairo", "London", "10:00 AM", 50, 5000));
            flights.add(new Flight("MS202", "EgyptAir", "Cairo", "Dubai", "2:00 PM", 30, 2500));
            flights.add(new Flight("EK303", "Emirates", "Dubai", "Paris", "8:00 AM", 40, 6000));
        }
    }

    // Check if username already exists
    public boolean usernameExists(String username) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    // Simple password validation: at least 6 chars, letters and numbers
    public boolean isValidPassword(String password) {
        if (password.length() < 6) {
            return false;
        }
        boolean hasLetter = false;
        boolean hasNumber = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isLetter(c)) {
                hasLetter = true;
            }
            if (Character.isDigit(c)) {
                hasNumber = true;
            }
        }
        return hasLetter && hasNumber;
    }

    // Register new customer only
    public String registerCustomer(String name, String username, String password) {
        if (usernameExists(username)) {
            return "Username already exists.";
        }
        if (!isValidPassword(password)) {
            return "Password must be at least 6 characters and contain letters and numbers.";
        }

        String userId = String.valueOf(nextUserId++);
        Customer customer = new Customer(userId, username, password, name);
        users.add(customer);
        saveData();
        return "Account created successfully!";
    }

    // Login - demonstrates polymorphism (User can be Customer, Agent, or Administrator)
    public String login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                user.login(); // polymorphic call
                return "SUCCESS";
            }
        }
        return "Invalid username or password.";
    }

    public void logout() {
        if (currentUser != null) {
            currentUser.logout();
            currentUser = null;
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public ArrayList<Flight> getFlights() {
        return flights;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    // Search flights by origin or destination
    public ArrayList<Flight> searchFlights(String keyword) {
        ArrayList<Flight> results = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) {
            return flights;
        }
        String key = keyword.toLowerCase();
        for (Flight flight : flights) {
            if (flight.getOrigin().toLowerCase().contains(key)
                    || flight.getDestination().toLowerCase().contains(key)
                    || flight.getFlightNumber().toLowerCase().contains(key)) {
                results.add(flight);
            }
        }
        return results;
    }

    // Get bookings for the logged-in customer
    public ArrayList<Booking> getCustomerBookings() {
        ArrayList<Booking> customerBookings = new ArrayList<>();
        if (currentUser instanceof Customer) {
            Customer customer = (Customer) currentUser;
            for (Booking booking : bookings) {
                if (booking.getCustomer().getUserId().equals(customer.getUserId())) {
                    customerBookings.add(booking);
                }
            }
        }
        return customerBookings;
    }

    // Get flight price for payment preview
    public String getFlightPriceText(String flightNumber) {
        Flight flight = findFlightByNumber(flightNumber);
        if (flight == null) {
            return "Flight not found";
        }
        return String.valueOf(flight.getPrice());
    }

    // Create a booking with payment simulation
    public String createBooking(String flightNumber, String passengerName,
                                String passportNumber, String paymentMethod) {
        if (!(currentUser instanceof Customer)) {
            return "Only customers can create bookings.";
        }

        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            return "Please select a payment method.";
        }

        Customer customer = (Customer) currentUser;
        Flight flight = findFlightByNumber(flightNumber);

        if (flight == null) {
            return "Flight not found.";
        }

        if (!flight.reserveSeat()) {
            return "No seats available on this flight.";
        }

        String passengerId = String.valueOf(nextPassengerId++);
        Passenger passenger = new Passenger(passengerId, passengerName, passportNumber);

        String bookingId = String.valueOf(nextBookingId++);
        Booking booking = new Booking(bookingId, customer, flight, passenger);

        // Create and process payment
        Payment payment = new Payment("P" + bookingId, flight.getPrice(), paymentMethod);
        if (!payment.processPayment()) {
            // Payment failed - give the seat back
            flight.setAvailableSeats(flight.getAvailableSeats() + 1);
            return "Payment failed. Please check payment method and try again.";
        }

        booking.setPayment(payment);
        booking.confirmBooking();
        bookings.add(booking);
        saveData();

        return "Payment successful!\n"
                + payment.displayPayment() + "\n\n"
                + "Booking confirmed! ID: " + bookingId;
    }

    public Flight findFlightByNumber(String flightNumber) {
        for (Flight flight : flights) {
            if (flight.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                return flight;
            }
        }
        return null;
    }

    // Agent/Admin: add a new flight
    public String addFlight(String flightNumber, String airline, String origin,
                            String destination, String departureTime, int seats, double price) {
        if (findFlightByNumber(flightNumber) != null) {
            return "Flight number already exists.";
        }
        Flight flight = new Flight(flightNumber, airline, origin, destination, departureTime, seats, price);
        flights.add(flight);
        saveData();
        return "Flight added successfully.";
    }

    // Agent/Admin: remove a flight
    public String removeFlight(String flightNumber) {
        Flight flight = findFlightByNumber(flightNumber);
        if (flight == null) {
            return "Flight not found.";
        }
        flights.remove(flight);
        saveData();
        return "Flight removed successfully.";
    }

    // Build a string of all flights for display
    public String getAllFlightsText() {
        if (flights.isEmpty()) {
            return "No flights available.";
        }
        StringBuilder sb = new StringBuilder();
        for (Flight flight : flights) {
            sb.append(flight.displayFlight()).append("\n");
        }
        return sb.toString();
    }

    // Build a string of customer bookings for display
    public String getCustomerBookingsText() {
        ArrayList<Booking> customerBookings = getCustomerBookings();
        if (customerBookings.isEmpty()) {
            return "You have no bookings yet.";
        }
        StringBuilder sb = new StringBuilder();
        for (Booking booking : customerBookings) {
            sb.append(booking.displayBooking()).append("\n---\n");
        }
        return sb.toString();
    }
}
