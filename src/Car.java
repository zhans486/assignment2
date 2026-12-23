/**
 * Represents a passenger car extending Vehicle.
 */
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = (fuelType != null && !fuelType.isBlank()) ? fuelType : "Unknown";
    }

    public Car(String brand, int year, int doors, String fuelType, Driver driver) {
        super(brand, year, driver);
        this.doors = doors;
        this.fuelType = (fuelType != null && !fuelType.isBlank()) ? fuelType : "Unknown";
    }

    
    public void startEngine() {
        System.out.println("Car engine (" + brand + ", " + fuelType + ") started with a key ignition.");
    }

 
    public void stopEngine() {
        System.out.println("Car engine (" + brand + ") stopped.");
    }

    
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car | Doors: " + doors + " | Fuel: " + fuelType);
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }
}
