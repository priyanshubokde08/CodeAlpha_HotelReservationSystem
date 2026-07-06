import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    // ==========================
    // Save Rooms
    // ==========================

    public static void saveRooms(List<Room> rooms, String fileName) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            for (Room room : rooms) {
                writer.println(room);
            }

        } catch (IOException e) {
            System.out.println("Saving room data.");
            e.printStackTrace();
        }
    }

    // ==========================
    // Load Rooms
    // ==========================

    public static List<Room> loadRooms(String fileName) {

        List<Room> rooms = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists()) {
            return rooms;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                rooms.add(new Room(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        Double.parseDouble(data[3]),
                        Boolean.parseBoolean(data[4])
                ));
            }

        } catch (Exception e) {
            System.out.println("Loading room data.");
            e.printStackTrace();
        }

        return rooms;
    }

    // ==========================
    // Save Reservations
    // ==========================

    public static void saveReservations(List<Reservation> reservations,
                                        String fileName) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            for (Reservation reservation : reservations) {

                writer.println("==================================");
                writer.println("BookingID=" + reservation.getBookingId());
                writer.println("CustomerID=" + reservation.getCustomer().getCustomerId());
                writer.println("CustomerName=" + reservation.getCustomer().getName());
                writer.println("Phone=" + reservation.getCustomer().getPhoneNumber());

                writer.println("RoomNumber=" + reservation.getRoom().getRoomNumber());
                writer.println("RoomCategory=" + reservation.getRoom().getCategory());
                writer.println("Capacity=" + reservation.getRoom().getCapacity());
                writer.println("Price=" + reservation.getRoom().getPrice());

                writer.println("CheckIn=" + reservation.getCheckInDate());
                writer.println("CheckOut=" + reservation.getCheckOutDate());
                writer.println("Nights=" + reservation.getNumberOfNights());

                writer.println("Amount=" + reservation.getTotalAmount());
                writer.println("PaymentMethod=" + reservation.getPaymentMethod());
                writer.println("PaymentStatus=" + reservation.getPaymentStatus());
                writer.println("BookingStatus=" + reservation.getBookingStatus());

                writer.println();

            }

        } catch (Exception e) {
            System.out.println("Saving reservation data.");
            e.printStackTrace();
        }

    }

    // ==========================
    // Load Reservations
    // ==========================

    public static List<Reservation> loadReservations(String fileName) {

        List<Reservation> reservations = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists()) {
            return reservations;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.startsWith("BookingID=")) {
                    continue;
                }

                String bookingId = line.split("=")[1];

                String customerId = reader.readLine().split("=")[1];
                String customerName = reader.readLine().split("=")[1];
                String phone = reader.readLine().split("=")[1];

                int roomNumber = Integer.parseInt(reader.readLine().split("=")[1]);
                String roomCategory = reader.readLine().split("=")[1];
                int capacity = Integer.parseInt(reader.readLine().split("=")[1]);
                double price = Double.parseDouble(reader.readLine().split("=")[1]);

                String checkIn = reader.readLine().split("=")[1];
                String checkOut = reader.readLine().split("=")[1];
                int nights = Integer.parseInt(reader.readLine().split("=")[1]);

                double amount = Double.parseDouble(reader.readLine().split("=")[1]);
                String paymentMethod = reader.readLine().split("=")[1];
                String paymentStatus = reader.readLine().split("=")[1];
                String bookingStatus = reader.readLine().split("=")[1];

                // Skip blank line
                reader.readLine();

                Customer customer = new Customer(
                        customerId,
                        customerName,
                        phone
                );

                Room room = new Room(
                        roomNumber,
                        roomCategory,
                        capacity,
                        price,
                        bookingStatus.equalsIgnoreCase("Cancelled")
                );

                Reservation reservation = new Reservation(
                        bookingId,
                        customer,
                        room,
                        checkIn,
                        checkOut,
                        nights,
                        amount,
                        paymentMethod,
                        paymentStatus,
                        bookingStatus
                );

                reservations.add(reservation);

            }

        } catch (Exception e) {
            System.out.println("Loading reservation data.");
            e.printStackTrace();
        }

        return reservations;

    }

}