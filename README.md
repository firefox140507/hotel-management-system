# 🏨 Hotel Management System (JavaFX)

A desktop-based Hotel Management Application built using **Java and
JavaFX** that simulates real-world hotel operations including room
management, guest booking, and check-out functionality.

------------------------------------------------------------------------

## 📌 Features

### 👨‍💼 Admin Console

-   Add new rooms (room number, type, price)
-   Delete rooms (only if not occupied)
-   Prevent duplicate room entries
-   Input validation and error handling

### 👤 Client Booking System

-   Book rooms with guest name and contact
-   Check room availability before booking
-   Confirmation dialog before booking
-   Check-out functionality with validation

### 📊 Live Room Directory

-   Real-time display of:
    -   Room number
    -   Room type
    -   Price per night
    -   Availability status
    -   Guest details
-   Automatically refreshes after every operation

------------------------------------------------------------------------

## 🧠 Tech Stack

-   **Language:** Java\
-   **GUI Framework:** JavaFX\
-   **Data Storage:** In-memory (`ArrayList<Room>`)\
-   **Concepts Used:** OOP, Event-Driven Programming

------------------------------------------------------------------------

## ⚙️ Core Functionalities

-   Add Room\
-   Delete Room\
-   Book Room\
-   Check-Out

------------------------------------------------------------------------

## ▶️ How to Run

1.  Install Java (JDK 11+)
2.  Install JavaFX SDK
3.  Compile and run:

javac HotelApp.java\
java HotelApp

------------------------------------------------------------------------

## ⚠️ Limitations

-   No database (data lost on restart)
-   No authentication system
-   No date-based booking

------------------------------------------------------------------------

## 🚀 Future Improvements

-   Database integration (MySQL/SQLite)
-   Login system
-   Booking with dates
-   Invoice generation

------------------------------------------------------------------------

## 👤 Author

A. Siddharth
