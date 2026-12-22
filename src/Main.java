/**
 * Entry point for the Vehicle Management System.
 * Demonstrates inheritance (including multi-level), abstraction,
 * composition/aggregation with Driver, and polymorphism via Vehicle arrays.
 */
public class Main {
    public static void main(String[] args) {
        // Create Driver objects
        Driver driver1 = new Driver("Aidos Nurpeisov", "KZ-482910");
        Driver driver2 = new Driver("Mussina Zhansaya", "KZ-739104");

        // Create Vehicle subclass instances
        Car car = new Car("Toyota Camry", 2023, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha MT-07", 2022, false);
        Truck truck = new Truck("Volvo FH16", 2021, 25.0, 4);

        // Multi-level inheritance bonus instances
        ElectricCar electricCar = new ElectricCar("Tesla Model 3", 2024, 4, 75.0, 560);
        HeavyTruck heavyTruck = new HeavyTruck("Scania R500", 2020, 40.0, 6, true);

        // Assign drivers (one driver associated with multiple vehicles -> aggregation)
        car.assignDriver(driver1);
        motorcycle.assignDriver(driver2);
        truck.assignDriver(driver1);
        electricCar.assignDriver(driver2);
        heavyTruck.assignDriver(driver1);

        // Store all vehicles in a Vehicle array (polymorphism)
        Vehicle[] vehicles = {car, motorcycle, truck, electricCar, heavyTruck};

        System.out.println("=== Vehicle Management System ===");
        System.out.println();

        for (Vehicle vehicle : vehicles) {
            if (vehicle != null) {
                vehicle.startEngine();
                vehicle.displayInfo();
                vehicle.displayDriver();
                vehicle.stopEngine();
                System.out.println("----------------------------------------");
            }
        }
    }
}
