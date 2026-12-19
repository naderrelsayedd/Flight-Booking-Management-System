package gui;

import system.BookingSystem;

import javax.swing.*;
import java.awt.*;


 // Agent / Administrator dashboard

public class AgentAdminDashboard extends JFrame {
    private BookingSystem bookingSystem;
    private StartWindow startWindow;

    public AgentAdminDashboard(BookingSystem bookingSystem, StartWindow startWindow) {
        this.bookingSystem = bookingSystem;
        this.startWindow = startWindow;

        String role = bookingSystem.getCurrentUser().getRole();
        setTitle(MakaremTheme.APP_NAME + " - " + role);
        setSize(460, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        MakaremTheme.styleFrame(this);

        JPanel root = MakaremTheme.createRootPanel();
        root.add(MakaremTheme.createHeaderPanel(), BorderLayout.NORTH);

        JPanel card = MakaremTheme.createCardPanel(new GridLayout(5, 1, 12, 12));

        String welcomeName = bookingSystem.getCurrentUser().getName();
        JLabel welcomeLabel = MakaremTheme.createTitleLabel(
                "Welcome, " + welcomeName + " (" + role + ")");
        card.add(welcomeLabel);

        JButton addFlightButton = MakaremTheme.createPrimaryButton("Add Flight");
        JButton viewFlightsButton = MakaremTheme.createPrimaryButton("View Flights");
        JButton removeFlightButton = MakaremTheme.createSecondaryButton("Remove Flight");
        JButton logoutButton = MakaremTheme.createSecondaryButton("Logout");

        addFlightButton.addActionListener(e -> addFlight());
        viewFlightsButton.addActionListener(e -> viewFlights());
        removeFlightButton.addActionListener(e -> removeFlight());
        logoutButton.addActionListener(e -> logout());

        card.add(addFlightButton);
        card.add(viewFlightsButton);
        card.add(removeFlightButton);
        card.add(logoutButton);

        root.add(card, BorderLayout.CENTER);
        add(root);
    }

    private void addFlight() {
        JTextField flightNumberField = MakaremTheme.createTextField();
        JTextField airlineField = MakaremTheme.createTextField();
        JTextField originField = MakaremTheme.createTextField();
        JTextField destinationField = MakaremTheme.createTextField();
        JTextField timeField = MakaremTheme.createTextField();
        JTextField seatsField = MakaremTheme.createTextField();
        JTextField priceField = MakaremTheme.createTextField();

        Object[] fields = {
                MakaremTheme.createLabel("Flight Number:"), flightNumberField,
                MakaremTheme.createLabel("Airline:"), airlineField,
                MakaremTheme.createLabel("Origin:"), originField,
                MakaremTheme.createLabel("Destination:"), destinationField,
                MakaremTheme.createLabel("Departure Time:"), timeField,
                MakaremTheme.createLabel("Available Seats:"), seatsField,
                MakaremTheme.createLabel("Price:"), priceField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Flight",
                JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                int seats = Integer.parseInt(seatsField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());
                String result = bookingSystem.addFlight(
                        flightNumberField.getText().trim(),
                        airlineField.getText().trim(),
                        originField.getText().trim(),
                        destinationField.getText().trim(),
                        timeField.getText().trim(),
                        seats,
                        price
                );
                MakaremTheme.showMessage(this, result);
            } catch (NumberFormatException ex) {
                MakaremTheme.showMessage(this, "Seats and price must be numbers.");
            }
        }
    }

    private void viewFlights() {
        MakaremTheme.showScrollMessage(this, "All Flights",
                bookingSystem.getAllFlightsText());
    }

    private void removeFlight() {
        String flightNumber = JOptionPane.showInputDialog(this,
                "Enter flight number to remove:", "Remove Flight",
                JOptionPane.QUESTION_MESSAGE);
        if (flightNumber != null && !flightNumber.trim().isEmpty()) {
            String result = bookingSystem.removeFlight(flightNumber.trim());
            MakaremTheme.showMessage(this, result);
        }
    }

    private void logout() {
        bookingSystem.logout();
        dispose();
        startWindow.showAgain();
    }
}
