package gui;

import system.BookingSystem;

import javax.swing.*;
import java.awt.*;

 // Customer dashboard

public class CustomerDashboard extends JFrame {
    private BookingSystem bookingSystem;
    private StartWindow startWindow;

    public CustomerDashboard(BookingSystem bookingSystem, StartWindow startWindow) {
        this.bookingSystem = bookingSystem;
        this.startWindow = startWindow;

        setTitle(MakaremTheme.APP_NAME + " - Customer");
        setSize(460, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        MakaremTheme.styleFrame(this);

        JPanel root = MakaremTheme.createRootPanel();
        root.add(MakaremTheme.createHeaderPanel(), BorderLayout.NORTH);

        JPanel card = MakaremTheme.createCardPanel(new GridLayout(5, 1, 12, 12));

        String welcomeName = bookingSystem.getCurrentUser().getName();
        JLabel welcomeLabel = MakaremTheme.createTitleLabel("Welcome, " + welcomeName);
        card.add(welcomeLabel);

        JButton viewFlightsButton = MakaremTheme.createPrimaryButton("View Flights");
        JButton bookFlightButton = MakaremTheme.createPrimaryButton("Book Flight");
        JButton myBookingsButton = MakaremTheme.createSecondaryButton("My Bookings");
        JButton logoutButton = MakaremTheme.createSecondaryButton("Logout");

        viewFlightsButton.addActionListener(e -> viewFlights());
        bookFlightButton.addActionListener(e -> openBookingWindow());
        myBookingsButton.addActionListener(e -> viewMyBookings());
        logoutButton.addActionListener(e -> logout());

        card.add(viewFlightsButton);
        card.add(bookFlightButton);
        card.add(myBookingsButton);
        card.add(logoutButton);

        root.add(card, BorderLayout.CENTER);
        add(root);
    }

    private void viewFlights() {
        MakaremTheme.showScrollMessage(this, "Available Flights",
                bookingSystem.getAllFlightsText());
    }

    private void openBookingWindow() {
        new BookingWindow(bookingSystem, this).setVisible(true);
    }

    private void viewMyBookings() {
        MakaremTheme.showScrollMessage(this, "My Bookings",
                bookingSystem.getCustomerBookingsText());
    }

    private void logout() {
        bookingSystem.logout();
        dispose();
        startWindow.showAgain();
    }
}
