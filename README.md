# Hotel Management System

A Java Swing desktop application for managing hotel guest bookings, built using Object-Oriented Programming (OOP) principles for the **DIU OOP Lab Final (Fall 2026)**.

---

## Features
- **Add Booking**: Register new guests with room number, room type (`Standard`, `Deluxe`, `Suite`), number of nights, and nightly rate.
- **Room Occupancy Check**: Prevents double-booking a room that is already occupied.
- **Auto-Calculated Billing**: Automatically computes each guest's total bill (`nights * pricePerNight`) and live total revenue across all bookings.
- **Search, Update & Delete**: Look up bookings by Guest ID, edit existing records, or remove bookings with confirmation dialogs.
- **Input Validation**: Validates required fields and numeric inputs (`nights > 0`, `pricePerNight > 0`) with clear error messages.
- **Interactive Table**: Click any row in the bookings table to load its details into the form.

---

## Project Structure
```text
HotelManagementSystem/
├── src/
│   ├── main/
│   │   └── Main.java                 # Application entry point (launches GUI on EDT)
│   ├── model/
│   │   ├── Person.java               # Abstract base class (name, email, phone)
│   │   └── Guest.java                # Subclass of Person (room, nights, billing)
│   ├── service/
│   │   └── HotelService.java         # ArrayList-based CRUD & revenue logic
│   └── ui/
│       └── HotelManagementGUI.java   # Swing JFrame & JTable user interface
├── bin/                              # Compiled .class files
├── .project                          # Eclipse project metadata
└── .classpath                        # Eclipse classpath configuration
```

---

## OOP Concepts Applied
- **Abstraction**: `Person` is an abstract class declaring `abstract void displayDetails()`.
- **Inheritance**: `Guest extends Person` and calls `super(name, email, phone)`.
- **Encapsulation**: Private fields in `Person` and `Guest` accessed via public getters and setters.
- **Polymorphism**: `Guest` overrides `displayDetails()` from `Person`.
- **Collections (`ArrayList`)**: `HotelService` stores and manages `Guest` objects in an `ArrayList<Guest>`.
- **Exception Handling**: `HotelManagementGUI` catches `NumberFormatException` during input validation.

---

## How to Run

### Using Eclipse IDE
1. Open Eclipse IDE -> **File** -> **Import...** -> **General** -> **Existing Projects into Workspace**.
2. Select the `HotelManagementSystem` folder and click **Finish**.
3. Expand `src/main/`, right-click `Main.java`, and select **Run As** -> **Java Application**.

### Using Command Line (`javac` / `java`)
From inside the `HotelManagementSystem` directory:
```powershell
javac -d bin src/main/Main.java src/model/*.java src/service/*.java src/ui/*.java
java -cp bin main.Main
```

---

## Author
- **Student Name**: `Minhaz Uddin Shihab`
- **Student ID**: `241-35-499`
- **Semester**: Fall 2026
