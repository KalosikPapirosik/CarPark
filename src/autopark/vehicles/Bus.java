package autopark.vehicles;

public class Bus extends Vehicle{
    private int seatCount;

    public Bus(String model, String registrationNumber, String brand, int year, int seatCount) {
        super(model, registrationNumber, brand, year);
        if(seatCount > 0 && seatCount <= 50) this.seatCount = seatCount;
        else throw new IllegalArgumentException("Invalid seat count");
        type = VehicleType.BUS;
        status = VehicleStatus.FREE;
    }

    @Override
    public double conculateFuelConsumption(double distance) {
        return distance * 20 * (seatCount/2);
    }
}
