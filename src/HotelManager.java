import java.util.List;
import java.util.Scanner;

public class HotelManager {

    private List<Room> rooms;
    private List<Reservation> reservations;
    private Scanner sc;

    public HotelManager() {

        sc = new Scanner(System.in);

        rooms = FileManager.loadRooms("data/rooms.txt");
        reservations = FileManager.loadReservations("data/bookings.txt");

        // First time running the application
        if (rooms.isEmpty()) {

            initializeRooms();

            FileManager.saveRooms(rooms, "data/rooms.txt");

        }

    }

    // ==========================
    // Initialize Default Rooms
    // ==========================

    private void initializeRooms() {

        // Standard Rooms
        rooms.add(new Room(101, "Standard", 2, 1500, true));
        rooms.add(new Room(102, "Standard", 2, 1500, true));
        rooms.add(new Room(103, "Standard", 2, 1500, true));

        // Deluxe Rooms
        rooms.add(new Room(201, "Deluxe", 3, 2500, true));
        rooms.add(new Room(202, "Deluxe", 3, 2500, true));
        rooms.add(new Room(203, "Deluxe", 3, 2500, true));

        // Suite Rooms
        rooms.add(new Room(301, "Suite", 5, 5000, true));
        rooms.add(new Room(302, "Suite", 5, 5000, true));
        rooms.add(new Room(303, "Suite", 5, 5000, true));

    }
    // ==========================
    // Start Application
    // ==========================

    public void start() {

        while (true) {

            displayMenu();

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    searchRooms();
                    break;

                case 3:
                    bookRoom();
                    break;

                case 4:
                    viewReservations();
                    break;

                case 5:
                    searchReservation();
                    break;

                case 6:
                    cancelReservation();
                    break;

                case 7:
                    hotelStatistics();
                    break;

                case 8:

                    FileManager.saveRooms(rooms, "data/rooms.txt");
                    FileManager.saveReservations(reservations, "data/bookings.txt");

                    System.out.println("\nThank you for visiting Grand Horizon Hotel!");
                    return;

                default:
                    System.out.println("\nInvalid Choice! Please try again.");
            }

            System.out.println("\nPress Enter to Continue...");
            sc.nextLine();
        }

    }
    // ==========================
    // Display Main Menu
    // ==========================

    private void displayMenu() {

        System.out.println();
        System.out.println("==================================================");
        System.out.println("         GRAND HORIZON HOTEL SYSTEM");
        System.out.println("==================================================");
        System.out.println("1. View All Rooms");
        System.out.println("2. Search Available Rooms");
        System.out.println("3. Book Room");
        System.out.println("4. View Reservations");
        System.out.println("5. Search Reservation");
        System.out.println("6. Cancel Reservation");
        System.out.println("7. Hotel Statistics");
        System.out.println("8. Exit");
        System.out.println("==================================================");

        System.out.print("Enter Your Choice : ");

    }
    // ==========================
    // View All Rooms
    // ==========================

    private void viewRooms() {

        System.out.println("\n==================== ALL ROOMS ====================");

        System.out.printf("%-10s %-12s %-10s %-12s %-12s%n",
                "Room No",
                "Category",
                "Capacity",
                "Price",
                "Status");

        System.out.println("---------------------------------------------------------------");

        for (Room room : rooms) {

            System.out.printf("%-10d %-12s %-10d Rs. %-11.2f %-12s%n",
                    room.getRoomNumber(),
                    room.getCategory(),
                    room.getCapacity(),
                    room.getPrice(),
                    room.isAvailable() ? "Available" : "Booked");
        }

        System.out.println("==============================================================");

    }

    // ==========================
    // Search Available Rooms
    // ==========================

    private void searchRooms() {

        System.out.println("\n=========== SEARCH AVAILABLE ROOMS ===========");

        System.out.println("1. Standard");
        System.out.println("2. Deluxe");
        System.out.println("3. Suite");

        System.out.print("Enter Category Choice : ");
        int choice = sc.nextInt();
        sc.nextLine();

        String category;

        switch (choice) {

            case 1:
                category = "Standard";
                break;

            case 2:
                category = "Deluxe";
                break;

            case 3:
                category = "Suite";
                break;

            default:
                System.out.println("Invalid Choice!");
                return;

        }

        boolean found = false;

        System.out.println("\n========== AVAILABLE " + category.toUpperCase() + " ROOMS ==========");

        System.out.printf("%-10s %-10s %-12s %-12s%n",
                "Room No",
                "Capacity",
                "Price",
                "Status");

        System.out.println("------------------------------------------------------");

        for (Room room : rooms) {

            if (room.getCategory().equalsIgnoreCase(category)
                    && room.isAvailable()) {

                found = true;

                System.out.printf("%-10d %-10d Rs. %-11.2f %-12s%n",
                        room.getRoomNumber(),
                        room.getCapacity(),
                        room.getPrice(),
                        "Available");
            }

        }

        if (!found) {
            System.out.println("No Available Rooms Found.");
        }

        System.out.println("======================================================");

    }

    // ==========================
    // Book Room
    // ==========================

    private void bookRoom() {

        System.out.println("\n================ BOOK ROOM ================");

        System.out.print("Enter Customer Name : ");
        String name = sc.nextLine();

        if (!Validator.isValidName(name)) {
            System.out.println("Invalid Name.");
            return;
        }

        System.out.print("Enter Phone Number : ");
        String phone = sc.nextLine();

        if (!Validator.isValidPhone(phone)) {
            System.out.println("Invalid Phone Number.");
            return;
        }

        System.out.println("\nSelect Room Category");
        System.out.println("1. Standard");
        System.out.println("2. Deluxe");
        System.out.println("3. Suite");

        System.out.print("Enter Choice : ");
        int choice = sc.nextInt();
        sc.nextLine();

        String category;

        switch (choice) {

            case 1:
                category = "Standard";
                break;

            case 2:
                category = "Deluxe";
                break;

            case 3:
                category = "Suite";
                break;

            default:
                System.out.println("Invalid Choice.");
                return;

        }

        Room room = findAvailableRoom(category);

        if (room == null) {
            System.out.println("Sorry! No " + category + " rooms are available.");
            return;
        }

        System.out.print("Enter Check-In Date (dd/MM/yyyy) : ");
        String checkIn = sc.nextLine();

        if (!Validator.isValidDate(checkIn)) {
            System.out.println("Invalid Date.");
            return;
        }

        System.out.print("Enter Check-Out Date (dd/MM/yyyy) : ");
        String checkOut = sc.nextLine();

        if (!Validator.isValidDate(checkOut)) {
            System.out.println("Invalid Date.");
            return;
        }

        if (!Validator.isValidStay(
                Validator.parseDate(checkIn),
                Validator.parseDate(checkOut))) {

            System.out.println("Check-Out Date must be after Check-In Date.");
            return;
        }

        int nights = Utility.calculateNights(
                Validator.parseDate(checkIn),
                Validator.parseDate(checkOut));

        double totalAmount = nights * room.getPrice();

        System.out.println("\nPayment Method");
        System.out.println("1. Cash");
        System.out.println("2. Card");
        System.out.println("3. UPI");

        System.out.print("Enter Choice : ");
        int paymentChoice = sc.nextInt();
        sc.nextLine();

        String paymentMethod;

        switch (paymentChoice) {

            case 1:
                paymentMethod = "Cash";
                break;

            case 2:
                paymentMethod = "Card";
                break;

            case 3:
                paymentMethod = "UPI";
                break;

            default:
                System.out.println("Invalid Payment Method.");
                return;

        }

        Customer customer = new Customer(
                Utility.generateCustomerId(),
                name,
                phone
        );

        Payment payment = new Payment(
                Utility.generatePaymentId(),
                paymentMethod,
                totalAmount,
                "Pending"
        );

        payment.processPayment();

        Reservation reservation = new Reservation(
                Utility.generateBookingId(),
                customer,
                room,
                checkIn,
                checkOut,
                nights,
                totalAmount,
                paymentMethod,
                "Paid",
                "Confirmed"
        );

        reservations.add(reservation);

        room.setAvailable(false);

        FileManager.saveRooms(rooms, "data/rooms.txt");
        FileManager.saveReservations(reservations, "data/bookings.txt");

        System.out.println("\n=========== BOOKING SUCCESSFUL ===========");
        reservation.displayReservation();

    }

    // ==========================
    // View All Reservations
    // ==========================

    private void viewReservations() {

        if (reservations.isEmpty()) {
            System.out.println("\nNo Reservations Found.");
            return;
        }

        System.out.println("\n============= ALL RESERVATIONS =============");

        for (Reservation reservation : reservations) {
            reservation.displayReservation();
        }

        System.out.println("============================================");

    }

    // ==========================
    // Search Reservation
    // ==========================

    private void searchReservation() {

        if (reservations.isEmpty()) {
            System.out.println("\nNo Reservations Found.");
            return;
        }

        System.out.print("\nEnter Booking ID : ");
        String bookingId = sc.nextLine();

        Reservation reservation = findReservation(bookingId);

        if (reservation == null) {
            System.out.println("Reservation Not Found.");
            return;
        }

        System.out.println("\n============= RESERVATION DETAILS =============");
        reservation.displayReservation();

    }

    // ==========================
    // Cancel Reservation
    // ==========================

    private void cancelReservation() {

        if (reservations.isEmpty()) {
            System.out.println("\nNo Reservations Found.");
            return;
        }

        System.out.print("\nEnter Booking ID : ");
        String bookingId = sc.nextLine();

        Reservation reservation = findReservation(bookingId);

        if (reservation == null) {
            System.out.println("Reservation Not Found.");
            return;
        }

        if (reservation.getBookingStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println("Reservation is already cancelled.");
            return;
        }

        reservation.setBookingStatus("Cancelled");
        reservation.setPaymentStatus("Refunded");

        reservation.getRoom().setAvailable(true);

        FileManager.saveRooms(rooms, "data/rooms.txt");
        FileManager.saveReservations(reservations, "data/bookings.txt");

        System.out.println("\n====================================");
        System.out.println(" Reservation Cancelled Successfully ");
        System.out.println("====================================");

    }

    // ==========================
    // Hotel Statistics
    // ==========================

    private void hotelStatistics() {

        int totalRooms = rooms.size();
        int availableRooms = 0;
        int bookedRooms = 0;

        int standardRooms = 0;
        int deluxeRooms = 0;
        int suiteRooms = 0;

        for (Room room : rooms) {

            if (room.isAvailable()) {
                availableRooms++;
            } else {
                bookedRooms++;
            }

            switch (room.getCategory().toLowerCase()) {

                case "standard":
                    standardRooms++;
                    break;

                case "deluxe":
                    deluxeRooms++;
                    break;

                case "suite":
                    suiteRooms++;
                    break;

            }

        }

        double occupancyRate = 0;

        if (totalRooms > 0) {
            occupancyRate = (bookedRooms * 100.0) / totalRooms;
        }

        System.out.println("\n============== HOTEL STATISTICS ==============");

        System.out.println("Total Rooms       : " + totalRooms);
        System.out.println("Available Rooms   : " + availableRooms);
        System.out.println("Booked Rooms      : " + bookedRooms);

        System.out.println();

        System.out.println("Standard Rooms    : " + standardRooms);
        System.out.println("Deluxe Rooms      : " + deluxeRooms);
        System.out.println("Suite Rooms       : " + suiteRooms);

        System.out.printf("\nOccupancy Rate    : %.2f%%\n", occupancyRate);

        System.out.println("==============================================");

    }

    // ==========================
    // Find Available Room
    // ==========================

    private Room findAvailableRoom(String category) {

        for (Room room : rooms) {

            if (room.getCategory().equalsIgnoreCase(category)
                    && room.isAvailable()) {

                return room;
            }

        }

        return null;

    }

    // ==========================
    // Find Reservation By ID
    // ==========================

    private Reservation findReservation(String bookingId) {

        for (Reservation reservation : reservations) {

            if (reservation.getBookingId().equalsIgnoreCase(bookingId)) {
                return reservation;
            }

        }

        return null;

    }

}