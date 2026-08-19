# Hotel Reservation System

A desktop-based **Hotel Reservation System** developed in Java using Swing. The application provides a simple and professional interface for managing hotel rooms, guest information, reservations, cancellations, and payments.

The project focuses on applying **Object-Oriented Programming (OOP)** concepts and Java GUI development to a practical hotel management scenario.

## Overview

The Hotel Reservation System allows hotel staff to manage the main operations involved in room reservations from a single dashboard. Users can check room availability, create reservations, calculate booking costs, manage existing reservations, and process payments.

The interface is designed to be straightforward and easy to navigate, making the system suitable for a small hotel or as an academic Java project.

## Features

* **Dashboard**

  * Total room count
  * Available rooms
  * Booked rooms
  * Total reservations

* **Room Management**

  * Search rooms by room type
  * Display room number, type, price, and availability
  * Prevent booking of unavailable rooms

* **Reservation Management**

  * Add guest information
  * Select room type
  * Enter check-in and check-out dates
  * Specify number of guests
  * Automatically calculate total booking cost
  * Generate unique reservation IDs

* **Reservation Details**

  * View complete guest and booking information
  * View payment status
  * View room and pricing information

* **Cancellation**

  * Select and cancel existing reservations
  * Update room availability after cancellation

* **Payment Management**

  * Process payments using multiple payment methods
  * Track payment status
  * Prevent duplicate payments

* **Validation**

  * Required-field validation
  * Date format validation
  * Check-in/check-out validation
  * Guest number validation
  * Room availability validation

## Technology Stack

| Technology       | Purpose                                      |
| ---------------- | -------------------------------------------- |
| Java             | Core application development                 |
| Java Swing       | Graphical User Interface                     |
| Java Collections | Managing rooms and reservations              |
| Java Time API    | Date handling and calculations               |
| File Handling    | Saving reservation information               |
| OOP              | Application architecture and data management |

## Project Structure

```text
HotelReservationSystem/
│
├── src/
│   └── hotelreservationsystem/
│       ├── HotelGUI.java
│       ├── Hotel.java
│       ├── Room.java
│       ├── Guest.java
│       ├── Reservation.java
│       ├── Payment.java
│       └── FileManager.java
│
├── README.md
└── ...
```

The exact structure may differ depending on the IDE or project configuration.

## Getting Started

### Prerequisites

Before running the project, make sure you have:

* Java JDK 8 or later
* A Java-compatible IDE such as IntelliJ IDEA, Eclipse, NetBeans, or VS Code
* Basic Java project configuration

### Installation

Clone the repository:

```bash
git clone https://github.com/your-username/HotelReservationSystem.git
```

Navigate to the project directory:

```bash
cd HotelReservationSystem
```

Open the project in your preferred Java IDE and make sure all source files are located in the correct package:

```text
hotelreservationsystem
```

### Running the Application

Run the `HotelGUI.java` class.

The application will launch the main hotel dashboard, where you can search for rooms and manage reservations.

## Reservation Workflow

The typical booking process is:

```text
Enter Guest Information
        ↓
Select Room Type
        ↓
Enter Booking Dates
        ↓
Search Available Rooms
        ↓
Select a Room
        ↓
Confirm Reservation
        ↓
Calculate Total Amount
        ↓
Generate Reservation ID
```

After a reservation is created, it can be viewed from the **Reservations** section and paid for through the **Payments** section.

## Validation & Error Handling

The system includes basic validation to prevent common booking errors, including:

* Empty guest information
* Invalid guest numbers
* Incorrect date formats
* Check-out dates before or equal to check-in dates
* Invalid reservation IDs
* Attempting to book an unavailable room
* Attempting to pay for an already-paid reservation

## Screens & Interface

The application includes:

* Dashboard with hotel statistics
* New Reservation form
* Available Rooms table
* Reservation Management window
* Reservation Details dialog
* Payment processing dialog

The interface uses Java Swing components such as `JFrame`, `JPanel`, `JTable`, `JTextField`, `JComboBox`, `JButton`, and `JOptionPane`.

## Learning Objectives

This project demonstrates practical implementation of:

* Object-Oriented Programming
* Classes and objects
* Encapsulation
* Collections
* Exception handling
* Event-driven programming
* Java Swing GUI development
* File handling
* Date and time calculations
* Input validation
* Basic application architecture

## Future Improvements

The project can be extended with additional features such as:

* MySQL or PostgreSQL database integration
* Secure user authentication
* Admin and staff roles
* Customer accounts
* Room creation and editing
* Advanced search and filtering
* Printable invoices and receipts
* Email booking confirmations
* Online payment integration
* Reporting and analytics
* Reservation history
* Multi-hotel support

## Disclaimer

This project is intended primarily for **educational and demonstration purposes**. Payment processing and file storage are implemented as application-level functionality and should be replaced with secure, production-ready services before being used in a real hotel environment.

## Author

Developed as a Java-based hotel management project to demonstrate practical software development and Object-Oriented Programming concepts.

**If you find this project useful, consider giving the repository a ⭐ on GitHub.**
