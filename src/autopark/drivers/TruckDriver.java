package autopark.drivers;

import java.util.Set;

public class TruckDriver extends Driver{
    private double MaxCargoCapacity;

    public TruckDriver(Set<String> driverCategories, String licenseNumber, String lastName, String firstName, double maxCargoCapacity) {
        super(driverCategories, licenseNumber, lastName, firstName);
        if(maxCargoCapacity > 0) this.MaxCargoCapacity = maxCargoCapacity;
        else throw new IllegalArgumentException("Invalid max Cargo value");
    }
}
