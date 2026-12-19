package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

 //Makarem brand colors and shared GUI styling.

public class MakaremTheme {

    public static final String APP_NAME = "Makarem Flight Booking";
    public static final String COMPANY_NAME = "makarem";

    // Brand palette (from company logo)
    public static final Color PRIMARY = new Color(33, 150, 243);       // #2196F3
    public static final Color PRIMARY_LIGHT = new Color(30, 144, 255); // #1E90FF
    public static final Color PRIMARY_DARK = new Color(21, 101, 192);
    public static final Color BACKGROUND = new Color(10, 10, 12);     // near black
    public static final Color PANEL = new Color(22, 24, 30);
    public static final Color TEXT = new Color(245, 248, 255);
    public static final Color TEXT_MUTED = new Color(158, 172, 192);

    private static final String[] LOGO_PATHS = {
            "resources/makarem_logo.png",
            "resources/logo.png",
            "makarem_logo.png"
    };

    private static Font font(String name, int style, int size) {
        Font font = new Font(name, style, size);
        if (font.getFamily().equals(Font.DIALOG)) {
            font = new Font("Arial", style, size);
        }
        return font;
    }

    public static final Font FONT_LOGO = font("Segoe UI", Font.BOLD, 32);
    public static final Font FONT_TITLE = font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_SUBTITLE = font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_LABEL = font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BUTTON = font("Segoe UI", Font.BOLD, 13);

    public static void init() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
    }

    public static void styleFrame(JFrame frame) {
        frame.getContentPane().setBackground(BACKGROUND);
    }

    public static JPanel createRootPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBackground(BACKGROUND);
        panel.setBorder(new EmptyBorder(20, 28, 24, 28));
        return panel;
    }

    public static JPanel createCardPanel(LayoutManager layout) {
        JPanel card = new JPanel(layout);
        card.setBackground(PANEL);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(PRIMARY, 1, true),
                new EmptyBorder(18, 20, 18, 20)));
        return card;
    }

    // Header with company logo (image file or text fallback)
    public static JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel logoLabel = new JLabel();
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

        Image logoImage = loadLogoImage();
        if (logoImage != null) {
            int maxHeight = 90;
            int w = logoImage.getWidth(null);
            int h = logoImage.getHeight(null);
            int newW = (int) (w * ((double) maxHeight / h));
            Image scaled = logoImage.getScaledInstance(newW, maxHeight, Image.SCALE_SMOOTH);
            logoLabel.setIcon(new ImageIcon(scaled));
        } else {
            logoLabel.setText(COMPANY_NAME);
            logoLabel.setFont(FONT_LOGO);
            logoLabel.setForeground(PRIMARY_LIGHT);
        }

        JLabel subtitle = new JLabel("Flight Booking Management System");
        subtitle.setFont(FONT_SUBTITLE);
        subtitle.setForeground(TEXT_MUTED);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setBorder(new EmptyBorder(8, 0, 0, 0));

        JPanel textWrap = new JPanel(new BorderLayout());
        textWrap.setOpaque(false);
        textWrap.add(logoLabel, BorderLayout.CENTER);
        textWrap.add(subtitle, BorderLayout.SOUTH);

        header.add(textWrap, BorderLayout.CENTER);
        return header;
    }

    private static Image loadLogoImage() {
        for (String path : LOGO_PATHS) {
            File file = new File(path);
            if (file.exists()) {
                try {
                    BufferedImage img = ImageIO.read(file);
                    if (img != null) {
                        return img;
                    }
                } catch (IOException ignored) {
                }
            }
        }
        return null;
    }

    public static JLabel createTitleLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(FONT_TITLE);
        label.setForeground(TEXT);
        return label;
    }

    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(TEXT_MUTED);
        return label;
    }

    public static JLabel createValueLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(PRIMARY_LIGHT);
        return label;
    }

    public static JTextField createTextField() {
        JTextField field = new JTextField();
        styleInputField(field);
        return field;
    }

    public static JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        styleInputField(field);
        return field;
    }

    public static <T> JComboBox<T> createComboBox(T[] items) {
        JComboBox<T> box = new JComboBox<>(items);
        box.setFont(FONT_LABEL);
        box.setBackground(PANEL);
        box.setForeground(TEXT);
        return box;
    }

    private static void styleInputField(JTextField field) {
        field.setFont(FONT_LABEL);
        field.setBackground(new Color(32, 36, 44));
        field.setForeground(TEXT);
        field.setCaretColor(PRIMARY_LIGHT);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(PRIMARY_DARK, 1, true),
                new EmptyBorder(6, 8, 6, 8)));
    }

    public static JButton createPrimaryButton(String text) {
        JButton button = new JButton(text);
        styleButton(button, true);
        return button;
    }

    public static JButton createSecondaryButton(String text) {
        JButton button = new JButton(text);
        styleButton(button, false);
        return button;
    }

    private static void styleButton(JButton button, boolean primary) {
        button.setFont(FONT_BUTTON);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(10, 16, 10, 16));

        if (primary) {
            button.setBackground(PRIMARY);
            button.setForeground(Color.WHITE);
        } else {
            button.setBackground(new Color(40, 44, 52));
            button.setForeground(TEXT);
        }
    }

    public static void styleTextArea(JTextArea area) {
        area.setFont(FONT_LABEL);
        area.setBackground(new Color(32, 36, 44));
        area.setForeground(TEXT);
        area.setCaretColor(PRIMARY_LIGHT);
        area.setBorder(new EmptyBorder(8, 8, 8, 8));
    }

    public static void showMessage(Component parent, String message) {
        showMessage(parent, message, "Makarem", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showMessage(Component parent, String message, String title, int type) {
        JOptionPane.showMessageDialog(parent, message, title, type);
    }

    public static int showConfirm(Component parent, String message, String title) {
        return JOptionPane.showConfirmDialog(parent, message, title, JOptionPane.YES_NO_OPTION);
    }

    public static void showScrollMessage(Component parent, String title, String content) {
        JTextArea area = new JTextArea(content);
        area.setEditable(false);
        styleTextArea(area);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(520, 320));
        scroll.getViewport().setBackground(area.getBackground());
        JOptionPane.showMessageDialog(parent, scroll, title, JOptionPane.PLAIN_MESSAGE);
    }
}
