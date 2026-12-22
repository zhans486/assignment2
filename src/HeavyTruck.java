/**
 * Represents a heavy-duty multi-axle truck, demonstrating multi-level inheritance:
 * HeavyTruck -> Truck -> Vehicle.
 */
public class HeavyTruck extends Truck {
    private boolean hasTrailer;

    public HeavyTruck(String brand, int year, double capacity, int numAxles, boolean hasTrailer) {
        super(brand, year, capacity, numAxles);
        this.hasTrailer = hasTrailer;
    }

    public HeavyTruck(String brand, int year, double capacity, int numAxles, boolean hasTrailer, Driver driver) {
        super(brand, year, capacity, numAxles, driver);
        this.hasTrailer = hasTrailer;
    }

    @Override
    public void startEngine() {
        System.out.println("HeavyTruck (" + brand + ") turbo-diesel engine engaged. Trailer attached: " + (hasTrailer ? "Yes" : "No"));
    }

    @Override
    public void stopEngine() {
        System.out.println("HeavyTruck (" + brand + ") air brakes locked and engine shut down.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sub-type: HeavyTruck | Trailer Attached: " + (hasTrailer ? "Yes" : "No"));
    }

    public boolean isHasTrailer() {
        return hasTrailer;
    }
}
