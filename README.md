# Assignment 2: Vehicle Management System

## A. Project Overview
The **Vehicle Management System** is a Java console application built to demonstrate core Object-Oriented Programming (OOP) principles: inheritance, abstraction, method overriding, composition, and aggregation.

- **Abstraction:** The `Vehicle` abstract class defines a common contract (`startEngine()` and `stopEngine()`) while providing shared state (`brand`, `year`, `driver`) and concrete helper methods (`displayInfo()`, `displayDriver()`).
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` directly extend `Vehicle`. Multi-level inheritance is implemented through `ElectricCar` (extends `Car`) and `HeavyTruck` (extends `Truck`).
- **Composition & Aggregation:** Each `Vehicle` holds a reference to a `Driver` object. Multiple vehicles can share the same `Driver` instance, demonstrating aggregation alongside null-safe handling.

## B. Class Hierarchy
```text
Vehicle (abstract)
├── Car
│   └── ElectricCar
├── Motorcycle
└── Truck
    └── HeavyTruck

Driver (associated with Vehicle)
```

### Overridden Methods
- `startEngine()` and `stopEngine()`: Overridden in every concrete subclass to print behavior specific to that vehicle type.
- `displayInfo()`: Overridden in subclasses using `super.displayInfo()` to append subtype-specific attributes (doors, fuel type, sidecar, cargo capacity, axles, battery capacity, trailer status).

### Access Modifiers
- `private`: Used for subclass-specific fields (`doors`, `fuelType`, `hasSidecar`, `capacity`, `numAxles`, `batteryCapacityKwh`, `rangeKm`, `hasTrailer`) and `Driver` fields (`name`, `licenseNumber`) to enforce encapsulation.
- `protected`: Used for `brand` and `year` in `Vehicle` so subclasses can access them directly.
- **default (package-private):** Used for the `driver` field in `Vehicle` so classes within the same package can inspect it while keeping it hidden from external packages.

## C. Instructions to Compile and Run
From the `src/` directory:
```bash
javac *.java
java Main
```

## D. Screenshots
UML class diagram is located at `docs/screenshots/uml-diagram.png`.
Program output screenshot can be placed in `docs/screenshots/` after running `java Main`.

## E. Reflection Section
Using inheritance simplified the design by placing shared attributes (`brand`, `year`, `driver`) and common logic (`displayInfo()`, `assignDriver()`, `displayDriver()`) inside the abstract `Vehicle` superclass. This eliminated code duplication across `Car`, `Motorcycle`, `Truck`, and the multi-level subclasses (`ElectricCar`, `HeavyTruck`), while allowing all objects to be stored and processed uniformly inside a single `Vehicle[]` array.

Method overriding enabled each subclass to customize engine startup, shutdown, and display output without changing the calling code in `Main`. Working with `protected` and default (package-private) access modifiers required careful attention to package boundaries: `protected` made superclass fields directly accessible to subclasses, whereas the default modifier restricted `driver` strictly to classes inside the same package, reinforcing the need for explicit getters, setters, and null checks when linking `Driver` and `Vehicle` objects.
