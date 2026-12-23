/**
 * Represents a heavy truck extending Vehicle.
 */
public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    public Truck(String brand, int year, double capacity, int numAxles, Driver driver) {
        super(brand, year, driver);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    
    public void startEngine() {
        System.out.println("Truck diesel engine (" + brand + ") started with heavy rumble.");
    }

    public void stopEngine() {
        System.out.println("Truck diesel engine (" + brand + ") shut down safely.");
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck | Capacity: " + capacity + " tons | Axles: " + numAxles);
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }
}
