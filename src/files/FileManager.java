package files;
import models.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

//handle&saving
public class FileManager {
    private static final String USERS_FILE = "data/users.txt";
    private static final String FLIGHTS_FILE = "data/flights.txt";
    private static final String BOOKINGS_FILE = "data/bookings.txt";

    public FileManager() {
        // Create data folder if it does not exist
        File dataFolder = new File("data");
        if (!dataFolder.exists()) {
            dataFolder.mkdir();
        }
    }

    // Save all users to users.txt
    public void saveUsers(ArrayList<User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE))) {
            for (User user : users) {
                // Format: userId,username,password,name
                String line = user.getUserId() + "," + user.getUsername() + ","
                        + user.getPassword() + "," + user.getName() + "," + user.getRole();
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    // Load users from data file
    public void loadUsers(ArrayList<User> users) {
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String userId = parts[0];
                    String username = parts[1];
                    String password = parts[2];
                    String name = parts[3];
                    String role = parts[4];

                    // create the correct user
                    User user = createUserByRole(role, userId, username, password, name);
                    if (user != null) {
                        users.add(user);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
    }

    //create new user
    private User createUserByRole(String role, String userId, String username,
                                    String password, String name) {
        if (role.equals("Customer")) {
            return new Customer(userId, username, password, name);
        } else if (role.equals("Agent")) {
            return new Agent(userId, username, password, name);
        } else if (role.equals("Administrator")) {
            return new Administrator(userId, username, password, name);
        }
        return null;
    }

    // Save all flights to data file
    public void saveFlights(ArrayList<Flight> flights) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FLIGHTS_FILE))) {
            for (Flight flight : flights) {
                String line = flight.getFlightNumber() + "," + flight.getAirline() + ","
                        + flight.getOrigin() + "," + flight.getDestination() + ","
                        + flight.getDepartureTime() + "," + flight.getAvailableSeats() + ","
                        + flight.getPrice();
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving flights: " + e.getMessage());
        }
    }

    // Load flights from data file
    public void loadFlights(ArrayList<Flight> flights) {
        File file = new File(FLIGHTS_FILE);
        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length >= 7) {
                    Flight flight = new Flight(
                            parts[0], parts[1], parts[2], parts[3], parts[4],
                            Integer.parseInt(parts[5]), Double.parseDouble(parts[6])
                    );
                    flights.add(flight);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading flights: " + e.getMessage());
        }
    }

    // Save all bookings to data file
    public void saveBookings(ArrayList<Booking> bookings) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKINGS_FILE))) {
            for (Booking booking : bookings) {

                String line = booking.getBookingId() + ","
                        + booking.getCustomer().getUserId() + ","
                        + booking.getFlight().getFlightNumber() + ","
                        + booking.getPassenger().getPassengerId() + ","
                        + booking.getPassenger().getName() + ","
                        + booking.getPassenger().getPassportNumber() + ","
                        + booking.getStatus();

                if (booking.getPayment() != null) {
                    Payment payment = booking.getPayment();
                    line += "," + payment.getPaymentId() + ","
                            + payment.getAmount() + ","
                            + payment.getMethod() + ","
                            + payment.getStatus();
                }

                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    // Load bookings from data files
    public void loadBookings(ArrayList<Booking> bookings, ArrayList<User> users,
                             ArrayList<Flight> flights) {
        File file = new File(BOOKINGS_FILE);
        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length >= 7) {
                    String bookingId = parts[0];
                    String customerId = parts[1];
                    String flightNumber = parts[2];
                    String passengerId = parts[3];
                    String passengerName = parts[4];
                    String passport = parts[5];
                    String status = parts[6];

                    Customer customer = findCustomerById(users, customerId);
                    Flight flight = findFlightByNumber(flights, flightNumber);

                    if (customer != null && flight != null) {
                        Passenger passenger = new Passenger(passengerId, passengerName, passport);
                        Booking booking = new Booking(bookingId, customer, flight, passenger);
                        booking.setStatus(status);

                        // Load payment if saved in file
                        if (parts.length >= 11) {
                            String paymentId = parts[7];
                            double amount = Double.parseDouble(parts[8]);
                            String method = parts[9];
                            String paymentStatus = parts[10];
                            Payment payment = new Payment(paymentId, amount, method);
                            payment.setStatus(paymentStatus);
                            booking.setPayment(payment);
                        }

                        bookings.add(booking);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading bookings: " + e.getMessage());
        }
    }

    private Customer findCustomerById(ArrayList<User> users, String customerId) {
        for (User user : users) {
            if (user instanceof Customer && user.getUserId().equals(customerId)) {
                return (Customer) user;
            }
        }
        return null;
    }

    private Flight findFlightByNumber(ArrayList<Flight> flights, String flightNumber) {
        for (Flight flight : flights) {
            if (flight.getFlightNumber().equals(flightNumber)) {
                return flight;
            }
        }
        return null;
    }
}
