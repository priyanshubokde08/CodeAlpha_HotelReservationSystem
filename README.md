# 🏨 Grand Horizon Hotel Reservation System

A console-based Hotel Reservation System developed in Java as part of the **CodeAlpha Java Programming Internship**. The application allows users to search rooms, book reservations, cancel bookings, simulate payments, and manage hotel records using Object-Oriented Programming and File Handling.

---

## 📌 Features

- 🏨 View All Hotel Rooms
- 🔍 Search Available Rooms by Category
- 📅 Book a Room
- 👤 Customer Management
- 💳 Payment Simulation
- 📖 View All Reservations
- 🔎 Search Reservation by Booking ID
- ❌ Cancel Reservation
- 📊 Hotel Statistics Dashboard
- 💾 File Handling (Rooms & Reservations)
- ✔ Input Validation

---

## 🛠 Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Collections (ArrayList)
- File Handling
- Exception Handling
- Java Time API
- Console Application

---

## 📂 Project Structure

```
CodeAlpha_HotelReservationSystem
│
├── screenshots/
│
├── src/
│   ├── data/
│   │   ├── rooms.txt
│   │   └── bookings.txt
│   │
│   ├── Main.java
│   ├── HotelManager.java
│   ├── Room.java
│   ├── Customer.java
│   ├── Reservation.java
│   ├── Payment.java
│   ├── FileManager.java
│   ├── Utility.java
│   └── Validator.java
│
├── README.md
├── LICENSE
└── .gitignore
```

---

## 🚀 How to Run

1. Clone the repository

```bash
git clone https://github.com/your-username/CodeAlpha_HotelReservationSystem.git
```

2. Open the project in VS Code / IntelliJ IDEA.

3. Compile the project

```bash
javac Main.java
```

4. Run the project

```bash
java Main
```

---

## 🏨 Room Categories

| Category | Capacity | Price |
|----------|---------:|------:|
| Standard | 2 Guests | Rs. 1500 |
| Deluxe | 3 Guests | Rs. 2500 |
| Suite | 5 Guests | Rs. 5000 |

---

## 📋 Functionalities

### View Rooms
- Display all hotel rooms
- View room category, capacity, price and availability

### Search Rooms
- Search available rooms by category
- Display only available rooms

### Book Room
- Customer Details
- Room Allocation
- Check-in / Check-out
- Automatic Bill Calculation
- Payment Simulation
- Booking Confirmation

### Reservations
- View all reservations
- Search reservation by Booking ID
- Cancel reservation

### Statistics
- Total Rooms
- Available Rooms
- Booked Rooms
- Occupancy Rate
- Room Category Summary

---

## 💾 File Storage

The application stores data using text files.

```
src/data/rooms.txt
src/data/bookings.txt
```

Data is automatically loaded when the application starts and saved after every booking or cancellation.

---

## 📚 OOP Concepts Used

- Classes & Objects
- Constructors
- Encapsulation
- Composition
- ArrayList
- File Handling
- Exception Handling
- Method Overriding
- Input Validation

---

## 📸 Screenshots

Add screenshots of:

- Main Menu
- View Rooms
- Book Room
- Reservation Details
- Hotel Statistics

inside the `screenshots` folder.

---

## 🔮 Future Improvements

- GUI using Java Swing
- Admin Login
- Customer Login
- Database Integration (MySQL)
- Online Payment Gateway
- Email Notifications
- Room Service Management

---

## 👨‍💻 Developer

**Priyanshu Bokde**

Developed as part of the **CodeAlpha Java Programming Internship**.

---

## 📄 License

This project is licensed under the MIT License.