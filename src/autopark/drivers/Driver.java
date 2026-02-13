package autopark.drivers;

import autopark.interfaces.Searchable;
import autopark.vehicles.Vehicle;

import java.util.Objects;
import java.util.Set;

public class Driver implements Searchable<Driver> {
    protected String firstName;
    protected String lastName;
    protected String licenseNumber;
    protected Vehicle assignedVehicle;
    protected Set<String> driverCategories;

    public Driver(Set<String> driverCategories, String licenseNumber, String lastName, String firstName) {
        this.driverCategories = driverCategories;
        if(!licenseNumber.isBlank() && !lastName.isBlank() && !firstName.isBlank()) {
            this.licenseNumber = licenseNumber;
            this.lastName = lastName;
            this.firstName = firstName;
        } else throw new IllegalArgumentException("lastName or firstName or licenseNumber is invalid");
    }

    public boolean assignVehicle(Vehicle vehicle){
        if (vehicle != null && assignedVehicle == null){
            assignedVehicle = vehicle;
            return true;
        } else throw new IllegalArgumentException("Vehicle is invalid");
    }

    public boolean releaseVehicle(Vehicle vehicle){
        if(vehicle != null && vehicle == assignedVehicle){
            assignedVehicle = null;
            return true;
        } else throw new IllegalArgumentException("Vehicle is invalid");
    }

    public String getDriverDetails(){
        return "";
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Driver driver = (Driver) o;
        return Objects.equals(firstName, driver.firstName) && Objects.equals(lastName, driver.lastName) && Objects.equals(licenseNumber, driver.licenseNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, licenseNumber);
    }

    public Set<String> getDriverCategories() {
        return driverCategories;
    }
}
