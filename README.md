# Parking Lot - Low-Level Design (LLD)

A Java-based object-oriented implementation of a complete Parking Lot system. This project demonstrates core Low-Level Design concepts, design patterns, and strict adherence to **SOLID principles**.

## Features
* **Multi-Vehicle Support:** Handles different types of vehicles (Cars, Motorcycles) using an extensible class hierarchy.
* **Smart Spot Allocation:** Automatically assigns vehicles to the correct spot type (Compact, Motorcycle, Large).
* **Ticketing System:** Generates tickets upon entry to track vehicle details and entry times.
* **Dynamic Pricing:** Implements the **Strategy Design Pattern** for calculating fees (e.g., `HourlyPricingStrategy`), making it easy to add new pricing models (like weekend surges or VIP rates) without modifying core logic.
* **Capacity Management:** Gracefully handles edge cases, such as when the parking lot is completely full.

## Project Structure
* `Main.java` - The entry point and client simulation.
* `ParkingLot.java` - The core orchestrator managing spots and ticketing.
* `ParkingSpot.java` - Represents an individual parking space and its state.
* `Vehicle.java`, `Car.java`, `Motorcycle.java` - The vehicle class hierarchy demonstrating the Liskov Substitution Principle.
* `PricingStrategy.java`, `HourlyPricingStrategy.java` - Interfaces and concrete classes for fee calculation.
* `Ticket.java` - Represents a transaction.
* `Enums` (`SpotType`, `VehicleType`, `TicketStatus`) - Enforces type safety across the system.

## Design Patterns Used
* **Strategy Pattern:** Used for `PricingStrategy` to decouple the fee calculation logic from the `ParkingLot` system.
* **Dependency Injection:** The `ParkingLot` class receives its inventory and pricing strategy via its constructor, making it highly testable and loosely coupled.

## How to Run
1. Ensure you have the Java Development Kit (JDK) installed.
2. Clone this repository and open the project in your preferred IDE (e.g., IntelliJ IDEA, Eclipse, VS Code).
3. Navigate to `Main.java`.
4. Run the `main` method to see the simulation of vehicles entering, parking, exiting, and paying fees.