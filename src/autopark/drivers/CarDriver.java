package autopark.drivers;

import java.util.Set;

public class CarDriver extends Driver{
    private int CarDriverEx;

    public CarDriver(Set<String> driverCategories, String licenseNumber, String lastName, String firstName, int carDriverEx) {
        super(driverCategories, licenseNumber, lastName, firstName);
        if(carDriverEx > 0) this.CarDriverEx = carDriverEx;
        else throw new IllegalArgumentException("Car driver value is invalid");
    }
}
