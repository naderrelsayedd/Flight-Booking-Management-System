package models;
public class Payment {
    private String paymentId;
    private double amount;
    private String method;
    private String status;

    public Payment(String paymentId, double amount, String method) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.method = method;
        this.status = "Pending";
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Simulated payment processing
    public boolean processPayment() {
        if (amount <= 0) {
            status = "Failed";
            return false;
        }
        if (method == null || method.trim().isEmpty()) {
            status = "Failed";
            return false;
        }
        // Simulate success for valid amount and method
        status = "Completed";
        return true;
    }

    public String displayPayment() {
        return "Payment ID: " + paymentId
                + " | Amount: " + amount
                + " | Method: " + method
                + " | Status: " + status;
    }
}
