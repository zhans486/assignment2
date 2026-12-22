/**
 * Represents a driver who can be associated with one or more vehicles.
 */
public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = (name != null && !name.isBlank()) ? name : "Unknown Driver";
        this.licenseNumber = (licenseNumber != null && !licenseNumber.isBlank()) ? licenseNumber : "N/A";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber != null && !licenseNumber.isBlank()) {
            this.licenseNumber = licenseNumber;
        }
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }
}
