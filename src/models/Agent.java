package models;
public class Agent extends User {

    public Agent(String userId, String username, String password, String name) {
        super(userId, username, password, name);
    }

    @Override
    public void login() {
        System.out.println("Agent " + getName() + " logged in.");
    }

    @Override
    public void logout() {
        System.out.println("Agent " + getName() + " logged out.");
    }

    @Override
    public String getRole() {
        return "Agent";
    }

    public void addFlight() {
        System.out.println("Agent is adding a flight...");
    }

    public void removeFlight() {
        System.out.println("Agent is removing a flight...");
    }

    public void viewFlights() {
        System.out.println("Agent is viewing flights...");
    }
}
