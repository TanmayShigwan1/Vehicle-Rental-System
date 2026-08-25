# 🚗 Vehicle Rental Management System

A Java-based Vehicle Rental Management System built to practice and demonstrate core Object-Oriented Programming concepts.

## 📌 About the Project

This project simulates a basic vehicle rental system where customers can rent and return different types of vehicles.

The system currently supports:

- 🚗 Cars
- 🏍️ Bikes
- 🚚 Trucks

Each vehicle type has its own rental cost calculation.

---

## ✨ Features

### Vehicle Management

- Add vehicles
- Display all vehicles
- Find vehicle by ID
- Remove vehicles
- Display available vehicles

### Customer Management

- Add customers
- Display all customers
- Find customer by ID
- Remove customers

### Rental Management

- Rent a vehicle
- Return a vehicle
- Find rental by ID
- Display all rentals
- Track rental status
- Automatically calculate rental cost
- Automatically update vehicle availability

---

## 🧠 OOP Concepts Used

This project was built to practice the following Java concepts:

- Encapsulation
- Inheritance
- Abstraction
- Polymorphism
- Method Overriding
- Constructors
- `this` keyword
- `super` keyword
- Getters and Setters
- ArrayList
- Object Composition
- Service Layer

---

## 🏗️ Project Architecture

```text
                    Vehicle
                 <<abstract>>
                      │
          ┌───────────┼───────────┐
          │           │           │
         Car         Bike        Truck
          │           │           │
          └───────────┴───────────┘
                      │
                      ▼
                    Rental
                      │
          ┌───────────┼───────────┐
          │           │           │
       Customer    Vehicle      Rental
          │
          ▼
   CustomerService

   VehicleService
   RentalService
