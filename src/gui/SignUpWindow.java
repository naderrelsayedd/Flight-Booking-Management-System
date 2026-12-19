package gui;

import system.BookingSystem;

import javax.swing.*;
import java.awt.*;

//Sign Up window-Customer registration
public class SignUpWindow extends JFrame {
    private BookingSystem bookingSystem;
    private StartWindow startWindow;
    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public SignUpWindow(BookingSystem bookingSystem, StartWindow startWindow) {
        this.bookingSystem = bookingSystem;
        this.startWindow = startWindow;

        setTitle(MakaremTheme.APP_NAME + " - Sign Up");
        setSize(460, 430);
        setLocationRelativeTo(null);
        MakaremTheme.styleFrame(this);

        JPanel root = MakaremTheme.createRootPanel();
        root.add(MakaremTheme.createHeaderPanel(), BorderLayout.NORTH);

        JPanel card = MakaremTheme.createCardPanel(new GridLayout(5, 2, 12, 12));
        card.add(MakaremTheme.createLabel("Name:"));
        nameField = MakaremTheme.createTextField();
        card.add(nameField);

        card.add(MakaremTheme.createLabel("Username:"));
        usernameField = MakaremTheme.createTextField();
        card.add(usernameField);

        card.add(MakaremTheme.createLabel("Password:"));
        passwordField = MakaremTheme.createPasswordField();
        card.add(passwordField);

        JButton createButton = MakaremTheme.createPrimaryButton("Create Account");
        JButton backButton = MakaremTheme.createSecondaryButton("Back");

        createButton.addActionListener(e -> handleSignUp());
        backButton.addActionListener(e -> goBack());

        card.add(createButton);
        card.add(backButton);

        root.add(card, BorderLayout.CENTER);
        add(root);
    }

    private void handleSignUp() {
        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            MakaremTheme.showMessage(this, "Please fill in all fields.");
            return;
        }

        String result = bookingSystem.registerCustomer(name, username, password);
        MakaremTheme.showMessage(this, result);

        if (result.contains("successfully")) {
            dispose();
            startWindow.showAgain();
        }
    }

    private void goBack() {
        dispose();
        startWindow.showAgain();
    }
}
