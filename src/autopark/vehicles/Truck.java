package autopark.vehicles;

public class Truck extends Vehicle{
    private double cargoCapacity;

    public Truck(String model, String registrationNumber, String brand, int year, double cargoCapacity) {
        super(model, registrationNumber, brand, year);
        if(cargoCapacity > 0) this.cargoCapacity = cargoCapacity;
        else throw new IllegalArgumentException("Cargo Capacity is invalid");
        type = VehicleType.TRUCK;
        status = VehicleStatus.FREE;
    }

    @Override
    public double conculateFuelConsumption(double distance) {
        return cargoCapacity/10 * distance * 20;
    }
}
