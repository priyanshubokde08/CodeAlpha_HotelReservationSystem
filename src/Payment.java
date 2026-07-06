public class Payment {

    private String paymentId;
    private String paymentMethod;
    private double amount;
    private String paymentStatus;

    public Payment(String paymentId, String paymentMethod, double amount, String paymentStatus) {
        this.paymentId = paymentId;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    // Getters

    public String getPaymentId() {
        return paymentId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    // Setter

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    // Simulate Payment

    public void processPayment() {

        System.out.println("\n======================================");
        System.out.println("        PAYMENT PROCESSING");
        System.out.println("======================================");

        System.out.println("Payment ID      : " + paymentId);
        System.out.println("Payment Method  : " + paymentMethod);
        System.out.println("Amount          : Rs. " + amount);

        paymentStatus = "Paid";

        System.out.println("\nPayment Successful ✔");
        System.out.println("Status          : " + paymentStatus);

        System.out.println("======================================\n");
    }

    // Display Payment Details

    public void displayPayment() {

        System.out.println("--------------------------------------");
        System.out.println("Payment ID      : " + paymentId);
        System.out.println("Method          : " + paymentMethod);
        System.out.println("Amount          : Rs. " + amount);
        System.out.println("Status          : " + paymentStatus);
        System.out.println("--------------------------------------");
    }

    // Save Payment Data

    @Override
    public String toString() {
        return paymentId + "," +
                paymentMethod + "," +
                amount + "," +
                paymentStatus;
    }
}