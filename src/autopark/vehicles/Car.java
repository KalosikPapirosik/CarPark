package autopark.vehicles;

public class Car  extends Vehicle{
    private int passangerCapasity;

    public Car(String model, String registrationNumber, String brand, int year, int passangerCapasity) {
        super(model, registrationNumber, brand, year);
        if(passangerCapasity > 0 && passangerCapasity < 8) this.passangerCapasity = passangerCapasity;
        else throw new IllegalArgumentException("Passanger Capacity is iunvalid");
        type = VehicleType.CAR;
        status = VehicleStatus.FREE;
    }

    @Override
    public double conculateFuelConsumption(double distance) {
        return distance * 8 * (passangerCapasity/2);
    }
}
