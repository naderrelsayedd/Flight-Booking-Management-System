package models;
public class Customer extends User {

    public Customer(String userId, String username, String password, String name) {
        super(userId, username, password, name);
    }

    @Override
    public void login() {
        System.out.println("Customer " + getName() + " logged in.");
    }

    @Override
    public void logout() {
        System.out.println("Customer " + getName() + " logged out.");
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    public void searchFlights() {
        System.out.println("Customer is searching for flights...");
    }

    public void createBooking() {
        System.out.println("Customer is creating a booking...");
    }

    public void viewBookings() {
        System.out.println("Customer is viewing bookings...");
    }
}
