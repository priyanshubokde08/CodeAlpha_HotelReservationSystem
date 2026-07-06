import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Utility {

    private static int customerCounter = 1;
    private static int bookingCounter = 1001;
    private static int paymentCounter = 1001;

    // Generate Customer ID

    public static String generateCustomerId() {
        return String.format("C%03d", customerCounter++);
    }

    // Generate Booking ID

    public static String generateBookingId() {
        return "BK" + bookingCounter++;
    }

    // Generate Payment ID

    public static String generatePaymentId() {
        return "PAY" + paymentCounter++;
    }

    // Calculate Number of Nights

    public static int calculateNights(LocalDate checkIn, LocalDate checkOut) {
        return (int) ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    // Print Title

    public static void printTitle(String title) {

        System.out.println("\n======================================================");
        System.out.printf("%30s%n", title);
        System.out.println("======================================================");
    }

    // Pause

    public static void pause() {

        System.out.println("\nPress Enter to continue...");
        try {
            System.in.read();
        } catch (Exception e) {

        }
    }

    // Clear Screen (works in most terminals)

    public static void clearScreen() {

        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    // Print Line

    public static void line() {
        System.out.println("------------------------------------------------------");
    }

    // Hotel Dashboard

    public static void printDashboard(int totalRooms, int availableRooms) {

        int bookedRooms = totalRooms - availableRooms;
        double occupancy = ((double) bookedRooms / totalRooms) * 100;

        System.out.println("======================================================");
        System.out.println("            GRAND HORIZON HOTEL");
        System.out.println("======================================================");
        System.out.println("Total Rooms      : " + totalRooms);
        System.out.println("Available Rooms  : " + availableRooms);
        System.out.println("Booked Rooms     : " + bookedRooms);
        System.out.printf("Occupancy Rate   : %.2f%%\n", occupancy);
        System.out.println("======================================================");
    }

}