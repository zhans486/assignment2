/**
 * Abstract superclass representing a generic vehicle.
 */
public abstract class Vehicle {
    protected String brand;
    protected int year;
    // Package-private (default) access to demonstrate default modifier usage within the package
    Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = (brand != null && !brand.isBlank()) ? brand : "Unknown Brand";
        this.year = year;
        this.driver = null;
    }

    public Vehicle(String brand, int year, Driver driver) {
        this(brand, year);
        this.driver = driver;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + " | Year: " + year);
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    public void displayDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Driver: Not assigned");
        }
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }
}
