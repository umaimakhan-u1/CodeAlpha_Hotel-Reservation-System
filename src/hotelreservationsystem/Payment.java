package hotelreservationsystem;

public class Payment {

    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Payment(
            double amount,
            String paymentMethod) {

        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "Pending";
    }

    public boolean processPayment() {

        if (amount > 0
                && paymentMethod != null
                && !paymentMethod.trim().isEmpty()) {

            paymentStatus = "Paid";

            return true;
        }

        paymentStatus = "Failed";

        return false;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
}