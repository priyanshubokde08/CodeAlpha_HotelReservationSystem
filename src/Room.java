public class Room {

    private int roomNumber;
    private String category;
    private int capacity;
    private double price;
    private boolean available;

    public Room(int roomNumber, String category, int capacity, double price, boolean available) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.capacity = capacity;
        this.price = price;
        this.available = available;
    }

    // Getters

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setter

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display Room Details

    public void displayRoom() {
        System.out.printf(
                "| %-8d | %-10s | %-8d | Rs. %-8.2f | %-10s |\n",
                roomNumber,
                category,
                capacity,
                price,
                available ? "Available" : "Booked");
    }

    // Save room data to file

    @Override
    public String toString() {
        return roomNumber + "," +
               category + "," +
               capacity + "," +
               price + "," +
               available;
    }
}