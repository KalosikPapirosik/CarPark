package autopark.vehicles;

import autopark.drivers.Driver;
import autopark.interfaces.Searchable;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Vehicle implements Searchable<Vehicle> {
    protected String brand;
    protected String model;
    protected String registrationNumber;
    protected Driver assignedDriver;
    protected int year;
    protected VehicleType type;
    protected VehicleStatus status;
    protected LocalDate dateOfassign;

    protected Vehicle(String model, String registrationNumber, String brand, int year) {
        if(!model.isBlank() && !registrationNumber.isBlank() && !brand.isBlank()) {
            this.model = model;
            this.registrationNumber = registrationNumber;
            this.brand = brand;
        } else throw new IllegalArgumentException("Model or registration Number or brand is invalid");
        if(year > 0) this.year = year;
        else throw new IllegalArgumentException("Year is negative");
    }

    public boolean assignToDriver(Driver driver, LocalDate date){
        if(driver != null && assignedDriver == null && status == VehicleStatus.FREE){
            if ((driver.getDriverCategories().contains("B") && type == VehicleType.CAR) ||
                    (driver.getDriverCategories().contains("C") && type == VehicleType.TRUCK) ||
                    (driver.getDriverCategories().contains("D") && type == VehicleType.BUS)){
                assignedDriver = driver;
                status = VehicleStatus.IN_RACE;
                dateOfassign = date;
                return true;
            } else return false;
        } else throw new IllegalArgumentException("Driver is null or vehicle is not for assign");
    }

    public boolean releaseFromDriver(Driver driver, LocalDate date){
        if(driver != null && assignedDriver == driver && status == VehicleStatus.IN_RACE){
            if (dateOfassign.toEpochDay() < date.toEpochDay()) {
                assignedDriver = null;
                status = VehicleStatus.FREE;
                int days = (int) (date.toEpochDay() - dateOfassign.toEpochDay());
                System.out.println("Сумма к оплате: " + (1000 * days));
                return true;
            } else throw new IllegalArgumentException("Invalid date");
        } else throw new IllegalArgumentException("Driver is null or car didn`t assigned");
    }

    public String getVehicleDetails(){
        return "This vehicle is: " + type.getValue() + " " + brand + " " + model + "\n" +
                "Regestration number is " + registrationNumber + " and car is disigned in " + year + ".\n" +
                "The car is " + status;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public Driver getAssignedDriver() {
        return assignedDriver;
    }

    public int getYear() {
        return year;
    }

    public VehicleType getType() {
        return type;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return year == vehicle.year && Objects.equals(brand, vehicle.brand) && Objects.equals(model, vehicle.model) && Objects.equals(registrationNumber, vehicle.registrationNumber) && type == vehicle.type && status == vehicle.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, registrationNumber, year, type, status);
    }

    public abstract double conculateFuelConsumption(double distance);
}
