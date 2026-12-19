package gui;

import system.BookingSystem;

import javax.swing.*;
import java.awt.*;

 //Booking and payment window
public class BookingWindow extends JFrame {
    private BookingSystem bookingSystem;
    private CustomerDashboard parentDashboard;
    private JTextField passengerNameField;
    private JTextField passportField;
    private JTextField flightNumberField;
    private JLabel amountLabel;
    private JComboBox<String> paymentMethodBox;

    public BookingWindow(BookingSystem bookingSystem, CustomerDashboard parentDashboard) {
        this.bookingSystem = bookingSystem;
        this.parentDashboard = parentDashboard;

        setTitle(MakaremTheme.APP_NAME + " - Book Flight");
        setSize(480, 520);
        setLocationRelativeTo(parentDashboard);
        MakaremTheme.styleFrame(this);

        JPanel root = MakaremTheme.createRootPanel();
        root.add(MakaremTheme.createHeaderPanel(), BorderLayout.NORTH);

        JPanel card = MakaremTheme.createCardPanel(new GridLayout(7, 2, 12, 12));

        card.add(MakaremTheme.createLabel("Passenger Name:"));
        passengerNameField = MakaremTheme.createTextField();
        card.add(passengerNameField);

        card.add(MakaremTheme.createLabel("Passport Number:"));
        passportField = MakaremTheme.createTextField();
        card.add(passportField);

        card.add(MakaremTheme.createLabel("Flight Number:"));
        flightNumberField = MakaremTheme.createTextField();
        card.add(flightNumberField);

        card.add(MakaremTheme.createLabel("Amount:"));
        amountLabel = MakaremTheme.createValueLabel("Enter flight number");
        card.add(amountLabel);

        card.add(MakaremTheme.createLabel("Payment Method:"));
        paymentMethodBox = MakaremTheme.createComboBox(
                new String[]{"Credit Card", "Debit Card", "PayPal"});
        card.add(paymentMethodBox);

        JButton checkPriceButton = MakaremTheme.createSecondaryButton("Check Price");
        JButton confirmButton = MakaremTheme.createPrimaryButton("Pay & Confirm");
        JButton cancelButton = MakaremTheme.createSecondaryButton("Cancel");

        checkPriceButton.addActionListener(e -> updateAmount());
        confirmButton.addActionListener(e -> confirmBooking());
        cancelButton.addActionListener(e -> dispose());

        card.add(checkPriceButton);
        card.add(confirmButton);
        card.add(new JLabel(""));
        card.add(cancelButton);

        root.add(card, BorderLayout.CENTER);
        add(root);
    }

    private void updateAmount() {
        String flightNumber = flightNumberField.getText().trim();
        if (flightNumber.isEmpty()) {
            MakaremTheme.showMessage(this, "Please enter a flight number.");
            return;
        }
        String price = bookingSystem.getFlightPriceText(flightNumber);
        if (price.equals("Flight not found")) {
            amountLabel.setText("Flight not found");
            amountLabel.setForeground(MakaremTheme.TEXT_MUTED);
        } else {
            amountLabel.setText(price);
            amountLabel.setForeground(MakaremTheme.PRIMARY_LIGHT);
        }
    }

    private void confirmBooking() {
        String passengerName = passengerNameField.getText().trim();
        String passport = passportField.getText().trim();
        String flightNumber = flightNumberField.getText().trim();
        String paymentMethod = (String) paymentMethodBox.getSelectedItem();

        if (passengerName.isEmpty() || passport.isEmpty() || flightNumber.isEmpty()) {
            MakaremTheme.showMessage(this, "Please fill in all fields.");
            return;
        }

        String price = bookingSystem.getFlightPriceText(flightNumber);
        if (price.equals("Flight not found")) {
            MakaremTheme.showMessage(this, "Flight not found.");
            return;
        }

        int choice = MakaremTheme.showConfirm(this,
                "Pay " + price + " using " + paymentMethod + "?",
                "Confirm Payment - Makarem");

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        String result = bookingSystem.createBooking(
                flightNumber, passengerName, passport, paymentMethod);

        MakaremTheme.showMessage(this, result);

        if (result.startsWith("Payment successful")) {
            dispose();
        }
    }
}
