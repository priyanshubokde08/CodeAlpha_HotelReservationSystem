public class Reservation {

    private String bookingId;
    private Customer customer;
    private Room room;

    private String checkInDate;
    private String checkOutDate;

    private int numberOfNights;
    private double totalAmount;

    private String paymentMethod;
    private String paymentStatus;
    private String bookingStatus;

    public Reservation(String bookingId,
                       Customer customer,
                       Room room,
                       String checkInDate,
                       String checkOutDate,
                       int numberOfNights,
                       double totalAmount,
                       String paymentMethod,
                       String paymentStatus,
                       String bookingStatus) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfNights = numberOfNights;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.bookingStatus = bookingStatus;
    }

    // Getters

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    // Setters

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    
    public void setRoom(Room room) {
        this.room = room;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    // Display Reservation

    public void displayReservation() {

        System.out.println("\n=================================================");
        System.out.println("              BOOKING DETAILS");
        System.out.println("=================================================");

        System.out.println("Booking ID      : " + bookingId);

        System.out.println("\nCustomer Details");
        System.out.println("------------------------------");
        System.out.println("Customer ID     : " + customer.getCustomerId());
        System.out.println("Name            : " + customer.getName());
        System.out.println("Phone Number    : " + customer.getPhoneNumber());

        System.out.println("\nRoom Details");
        System.out.println("------------------------------");
        System.out.println("Room Number     : " + room.getRoomNumber());
        System.out.println("Category        : " + room.getCategory());
        System.out.println("Capacity        : " + room.getCapacity());

        System.out.println("\nBooking Details");
        System.out.println("------------------------------");
        System.out.println("Check In        : " + checkInDate);
        System.out.println("Check Out       : " + checkOutDate);
        System.out.println("No. of Nights   : " + numberOfNights);

        System.out.println("\nPayment Details");
        System.out.println("------------------------------");
        System.out.println("Amount          : Rs ." + totalAmount);
        System.out.println("Payment Method  : " + paymentMethod);
        System.out.println("Payment Status  : " + paymentStatus);

        System.out.println("\nBooking Status  : " + bookingStatus);
        System.out.println("=================================================\n");
    }

    // Save reservation to file

    @Override
    public String toString() {

        return bookingId + "," +
                customer.getCustomerId() + "," +
                customer.getName() + "," +
                customer.getPhoneNumber() + "," +
                room.getRoomNumber() + "," +
                room.getCategory() + "," +
                checkInDate + "," +
                checkOutDate + "," +
                numberOfNights + "," +
                totalAmount + "," +
                paymentMethod + "," +
                paymentStatus + "," +
                bookingStatus;
    }
}
