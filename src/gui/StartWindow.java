package gui;

import system.BookingSystem;

import javax.swing.*;
import java.awt.*;

//First window: Login or Sign Up
public class StartWindow extends JFrame {
    private BookingSystem bookingSystem;

    public StartWindow(BookingSystem bookingSystem) {
        MakaremTheme.init();
        this.bookingSystem = bookingSystem;

        setTitle(MakaremTheme.APP_NAME);
        setSize(460, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        MakaremTheme.styleFrame(this);

        JPanel root = MakaremTheme.createRootPanel();
        root.add(MakaremTheme.createHeaderPanel(), BorderLayout.NORTH);

        JPanel card = MakaremTheme.createCardPanel(new GridLayout(3, 1, 12, 12));
        card.add(MakaremTheme.createTitleLabel("Welcome"));

        JButton loginButton = MakaremTheme.createPrimaryButton("Login");
        JButton signUpButton = MakaremTheme.createSecondaryButton("Sign Up");

        loginButton.addActionListener(e -> openLoginWindow());
        signUpButton.addActionListener(e -> openSignUpWindow());

        card.add(loginButton);
        card.add(signUpButton);

        root.add(card, BorderLayout.CENTER);
        add(root);
    }

    private void openLoginWindow() {
        new LoginWindow(bookingSystem, this).setVisible(true);
        setVisible(false);
    }

    private void openSignUpWindow() {
        new SignUpWindow(bookingSystem, this).setVisible(true);
        setVisible(false);
    }

    public void showAgain() {
        setVisible(true);
    }
}
