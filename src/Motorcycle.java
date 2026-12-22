/**
 * Represents a motorcycle extending Vehicle.
 */
public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    public Motorcycle(String brand, int year, boolean hasSidecar, Driver driver) {
        super(brand, year, driver);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle (" + brand + ") engine roared to life with kick/electric start.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle (" + brand + ") engine turned off.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Motorcycle | Has Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }

    public boolean isHasSidecar() {
        return hasSidecar;
    }
}
