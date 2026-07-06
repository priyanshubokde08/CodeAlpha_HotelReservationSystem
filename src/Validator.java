import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Validator {

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Validate Name

    public static boolean isValidName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return name.matches("[a-zA-Z ]+");
    }

    // Validate Phone Number

    public static boolean isValidPhone(String phone) {

        return phone.matches("[6-9]\\d{9}");
    }

    // Validate Menu Choice

    public static boolean isValidChoice(int choice, int min, int max) {

        return choice >= min && choice <= max;
    }

    // Validate Date Format

    public static boolean isValidDate(String date) {

        try {
            LocalDate.parse(date, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Convert String to LocalDate

    public static LocalDate parseDate(String date) {

        return LocalDate.parse(date, formatter);
    }

    // Check Check-Out > Check-In

    public static boolean isValidStay(LocalDate checkIn, LocalDate checkOut) {

        return checkOut.isAfter(checkIn);
    }

}