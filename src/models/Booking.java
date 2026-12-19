package models;
public class Booking {
    private String bookingId;
    private Customer customer;
    private Flight flight;
    private Passenger passenger;
    private Payment payment;  // composition: booking has-a payment
    private String status;

    public Booking(String bookingId, Customer customer, Flight flight, Passenger passenger) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.flight = flight;
        this.passenger = passenger;
        this.payment = null;
        this.status = "Pending";
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void confirmBooking() {
        status = "Confirmed";
    }

    public void cancelBooking() {
        status = "Cancelled";
    }

    public String displayBooking() {
        String text = "Booking ID: " + bookingId + "\n"
                + "Customer: " + customer.getName() + "\n"
                + "Flight: " + flight.displayFlight() + "\n"
                + passenger.displayPassenger() + "\n"
                + "Status: " + status;
        if (payment != null) {
            text += "\n" + payment.displayPayment();
        }
        return text;
    }
}
