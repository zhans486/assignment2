/**
 * Represents an electric car, demonstrating multi-level inheritance:
 * ElectricCar -> Car -> Vehicle.
 */
public class ElectricCar extends Car {
    private double batteryCapacityKwh;
    private int rangeKm;

    public ElectricCar(String brand, int year, int doors, double batteryCapacityKwh, int rangeKm) {
        super(brand, year, doors, "Electric");
        this.batteryCapacityKwh = batteryCapacityKwh;
        this.rangeKm = rangeKm;
    }

    public ElectricCar(String brand, int year, int doors, double batteryCapacityKwh, int rangeKm, Driver driver) {
        super(brand, year, doors, "Electric", driver);
        this.batteryCapacityKwh = batteryCapacityKwh;
        this.rangeKm = rangeKm;
    }

    @Override
    public void startEngine() {
        System.out.println("ElectricCar (" + brand + ") powered on silently. Battery: " + batteryCapacityKwh + " kWh.");
    }

    @Override
    public void stopEngine() {
        System.out.println("ElectricCar (" + brand + ") powered off and entered standby mode.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Capacity: " + batteryCapacityKwh + " kWh | Estimated Range: " + rangeKm + " km");
    }

    public double getBatteryCapacityKwh() {
        return batteryCapacityKwh;
    }

    public int getRangeKm() {
        return rangeKm;
    }
}
