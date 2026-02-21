# 🎬 Movie Ticket Booking System

A desktop-based **Movie Ticket Booking System** built entirely in Java, featuring a full graphical user interface using Java Swing. This project was developed as a university assignment in **2024** to demonstrate proficiency in **Java programming** and **Object-Oriented Programming (OOP)** principles.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technical Highlights](#technical-highlights)
- [Project Structure](#project-structure)
- [How to Run](#how-to-run)
- [Screenshots](#screenshots)
- [Author](#author)

---

## Overview

This application simulates a cinema ticket booking experience where users can browse available movies, purchase tickets for adults and children, select seats, and generate itemized receipts. The system supports user authentication (login/sign-up), guest access, member pricing discounts, and persistent data storage via file I/O.

The project showcases a solid understanding of Java fundamentals, GUI development, event-driven programming, and OOP design — all implemented without external libraries or frameworks beyond the standard Java SDK.

---

## Features

- **User Authentication** — Login and Sign-Up system with credential storage in a text file
- **Guest Mode** — Option to continue without creating an account
- **Admin Access** — Special admin login with program termination capability
- **Movie Catalog** — Paginated movie listing (2 pages, 4 movies each) with poster thumbnails
- **Dynamic Pricing** — Dual pricing model for Members (10% discount) and Non-Members
- **Ticket Selection** — Separate adult and child ticket selection via dropdown menus
- **Seat Selection** — Interactive 5×8 seat grid with real-time seat status tracking per movie
- **Multi-Movie Cart** — Ability to add tickets for multiple movies in a single session
- **Receipt Generation** — Detailed receipt display with tax calculation (6% SST) and file export
- **Sales Tracking** — Persistent sales data logging with customer counter
- **Movie Synopses** — Full plot descriptions for each movie on the ticket purchase screen

---

## Technical Highlights

### Object-Oriented Programming Concepts

| Concept | Implementation |
|---|---|
| **Inheritance** | All GUI classes extend `JFrame` |
| **Interface Implementation** | `ActionListener` interface for event handling across all interactive screens |
| **Encapsulation** | Private fields with controlled access through public methods |
| **Static Members** | Shared application state via `Main` class constants and `TicketSales` utility methods |
| **Collections Framework** | `HashMap` and `Map` for dynamic seat tracking, sales aggregation, and receipt data |
| **Polymorphism** | Method overriding (`actionPerformed`) across multiple classes |

### Java Technologies Used

- **Java Swing** — Full GUI development (`JFrame`, `JPanel`, `JButton`, `JLabel`, `JComboBox`, `JTextArea`, `JScrollPane`, `JPasswordField`)
- **Layout Managers** — `BorderLayout`, `GridBagLayout`, `FlowLayout` for responsive UI composition
- **File I/O** — `FileWriter`, `BufferedWriter`, `Scanner` for persistent user data, sales reports, and receipt generation
- **Image Processing** — Dynamic image resizing with `ImageIcon` and `Image.getScaledInstance()`
- **Event-Driven Architecture** — Centralized `ActionListener` pattern for handling user interactions

---

## Project Structure

```
movie-ticket-booking-system-java/
│
├── Main.java              # Application entry point, global constants, and shared utilities
├── Login.java             # User authentication screen with login/sign-up/guest options
├── SignUp.java            # New user registration with file-based credential storage
├── Movie.java             # Movie catalog page 1 (movies 1–4) with poster and pricing
├── Movie1.java            # Movie catalog page 2 (movies 5–8) with poster and pricing
├── TicketPurchase.java    # Ticket selection screen with synopsis, adult/child ticket options
├── MovieSeat.java         # Interactive seat selection grid with availability tracking
├── Receipt.java           # Receipt display with price breakdown, tax, and print-to-file
├── TicketSales.java       # Sales data management and file persistence utility class
│
├── icon/                  # UI icons (navigation buttons, seat indicators)
│   ├── back.png
│   ├── home.png
│   ├── chair_empty.png
│   └── chair_red.png
│
└── poster/                # Movie poster images
    ├── buas.jpeg
    ├── cinderella curse.jpg
    ├── despicable me 4.jpeg
    ├── how to make millions before grandma dies.jpg
    ├── insideout2.jpeg
    ├── the garfield.jpg
    ├── the wathcers.jpg
    └── zim zim ala kazim.jpg
```

---

## How to Run

### Prerequisites

- **Java Development Kit (JDK) 8** or higher

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/elgato-Nya/movie-ticket-booking-system-java.git
   cd movie-ticket-booking-system-java
   ```

2. **Compile all source files**
   ```bash
   javac *.java
   ```

3. **Run the application**
   ```bash
   java Main
   ```

> **Note:** Ensure you run the application from the project root directory so that the `icon/` and `poster/` asset paths resolve correctly.

---

## Application Flow

```
Login Screen
├── Sign Up → Register new account → Return to Login
├── Login (Member) → Movie Catalog (with 10% discount)
├── Login (Admin) → Program termination option
└── Continue as Guest → Movie Catalog (standard pricing)
      │
      └── Movie Catalog (Page 1 ↔ Page 2)
            │
            └── Select Movie → Ticket Purchase
                  │
                  └── Add to Cart → Seat Selection
                        ├── Select Another Movie → Back to Catalog
                        └── Confirm → Receipt
                              ├── Print → Generate receipt.txt → Logout
                              └── Reset → Start new session
```

---

## Author

**Afiq Sharifuzan**  
Developed as a university assignment in 2024.

---

*Built with ☕ Java — no external dependencies.*
