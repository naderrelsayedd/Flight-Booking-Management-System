import gui.StartWindow;
import system.BookingSystem;
import javax.swing.SwingUtilities;
public class Main {
    public static void main(String[] args) {
        //gui&bookingSystem
        SwingUtilities.invokeLater(() -> {
            BookingSystem bookingSystem = new BookingSystem();
            bookingSystem.loadData();
            bookingSystem.addSampleDataIfEmpty();
            bookingSystem.saveData();

            StartWindow startWindow = new StartWindow(bookingSystem);
            startWindow.setVisible(true);
        });
    }
}