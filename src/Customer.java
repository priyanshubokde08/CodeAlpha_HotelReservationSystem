public class Customer {

    private String customerId;
    private String name;
    private String phoneNumber;

    public Customer(String customerId, String name, String phoneNumber) {
        this.customerId = customerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // Getters

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Display Customer Details

    public void displayCustomer() {
        System.out.println("----------------------------------------");
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Name          : " + name);
        System.out.println("Phone Number  : " + phoneNumber);
        System.out.println("----------------------------------------");
    }

    // Save customer data

    @Override
    public String toString() {
        return customerId + "," + name + "," + phoneNumber;
    }
}