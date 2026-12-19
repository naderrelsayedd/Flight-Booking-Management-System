package gui;

import models.*;
import system.BookingSystem;

import javax.swing.*;
import java.awt.*;

// Login window
public class LoginWindow extends JFrame {
    private BookingSystem bookingSystem;
    private StartWindow startWindow;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginWindow(BookingSystem bookingSystem, StartWindow startWindow) {
        this.bookingSystem = bookingSystem;
        this.startWindow = startWindow;

        setTitle(MakaremTheme.APP_NAME + " - Login");
        setSize(460, 400);
        setLocationRelativeTo(null);
        MakaremTheme.styleFrame(this);

        JPanel root = MakaremTheme.createRootPanel();
        root.add(MakaremTheme.createHeaderPanel(), BorderLayout.NORTH);

        JPanel card = MakaremTheme.createCardPanel(new GridLayout(4, 2, 12, 12));
        card.add(MakaremTheme.createLabel("Username:"));
        usernameField = MakaremTheme.createTextField();
        card.add(usernameField);

        card.add(MakaremTheme.createLabel("Password:"));
        passwordField = MakaremTheme.createPasswordField();
        card.add(passwordField);

        JButton loginButton = MakaremTheme.createPrimaryButton("Login");
        JButton backButton = MakaremTheme.createSecondaryButton("Back");

        loginButton.addActionListener(e -> handleLogin());
        backButton.addActionListener(e -> goBack());

        card.add(loginButton);
        card.add(backButton);

        root.add(card, BorderLayout.CENTER);
        add(root);
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            MakaremTheme.showMessage(this, "Please enter username and password.");
            return;
        }

        String result = bookingSystem.login(username, password);

        if (result.equals("SUCCESS")) {
            User user = bookingSystem.getCurrentUser();
            dispose();

            if (user instanceof Customer) {
                new CustomerDashboard(bookingSystem, startWindow).setVisible(true);
            } else if (user instanceof Agent || user instanceof Administrator) {
                new AgentAdminDashboard(bookingSystem, startWindow).setVisible(true);
            }
        } else {
            MakaremTheme.showMessage(this, result, "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void goBack() {
        dispose();
        startWindow.showAgain();
    }
}
