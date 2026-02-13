package autopark;

import autopark.drivers.Driver;
import autopark.vehicles.Vehicle;
import autopark.vehicles.VehicleStatus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AutoparkManagmentSystem {
    private List<Vehicle> vehicles;
    private List<Driver> drivers;

    public AutoparkManagmentSystem() {
        vehicles = new ArrayList<>();
        drivers = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle){
        if (vehicle != null){
            vehicles.add(vehicle);
            System.out.println("Good");
        } else throw new IllegalArgumentException("Vehicle is invalid");
    }

    public void removeVehicle(Vehicle vehicle){
        if (vehicle != null && vehicles.contains(vehicle)){
            vehicles.remove(vehicle);
            System.out.println("Good");
        } else throw new IllegalArgumentException("Vehicle is invalid");
    }

    public void addDriver(Driver driver){
        if (driver != null && !drivers.contains(driver)){
            drivers.add(driver);
            System.out.println("Good");
        } else throw new IllegalArgumentException("Driver is invalid");
    }

    public void removeDriver(Driver driver){
        if (driver != null && drivers.contains(driver)){
            drivers.remove(driver);
            System.out.println("Good");
        } else throw new IllegalArgumentException("Driver is invalid");
    }

    public boolean assignVehicle(Driver driver, Vehicle vehicle, String date){
        if (driver != null && vehicle != null && drivers.contains(driver) && vehicles.contains(vehicle)){
            if (vehicle.assignToDriver(driver, LocalDate.parse(date))){
                driver.assignVehicle(vehicle);
                System.out.println("Good");
                return true;
            } else System.out.println("Машину взять не удалось");
        } else throw new IllegalArgumentException("Driver pr vehicle is invalid");
        return false;
    }

    public boolean releaseVehicle(Driver driver, Vehicle vehicle, String date){
        if (driver != null && vehicle != null && drivers.contains(driver) && vehicles.contains(vehicle)){
            if (driver.releaseVehicle(vehicle) && vehicle.releaseFromDriver(driver, LocalDate.parse(date))){
                System.out.println("Вы успешно вернули машину");
                return true;
            } else {
                System.out.println("Не удалось вернуть машину");
            }
        } else throw new IllegalArgumentException("Driver pr vehicle is invalid");
        return false;
    }

    public List<Driver> searchDrivers(String firstName, String lastName){
        List<Driver> search = new ArrayList<>();
        for (Driver driver : drivers){
            if (driver.getFirstName().equalsIgnoreCase(firstName) && driver.getLastName().equalsIgnoreCase(lastName)) search.add(driver);
        }
        return search;
    }

    public List<Vehicle> searchVehicle(String brand, String model){
        List<Vehicle> search = new ArrayList<>();
        for (Vehicle vehicle : vehicles){
            if (vehicle.getBrand().equalsIgnoreCase(brand) && vehicle.getModel().equalsIgnoreCase(model)) search.add(vehicle);
        }
        return search;
    }

    public List<Vehicle> getAvailableVehicle(){
        List<Vehicle> search = new ArrayList<>();
        for (Vehicle vehicle : vehicles){
            if (vehicle.getStatus() == VehicleStatus.FREE) search.add(vehicle);
        }
        return search;
    }

    public HashMap<Driver, Vehicle> getAssignedVehicle(){
        HashMap<Driver, Vehicle> search = new HashMap<>();
        for (Vehicle vehicle : vehicles){
            if (vehicle.getStatus() == VehicleStatus.IN_RACE) search.put(vehicle.getAssignedDriver(), vehicle);
        }
        return search;
    }

    public double calculateTotalFuelConsumption(double distance){
        double result = 0;
        for (Vehicle vehicle: vehicles){
            result += vehicle.conculateFuelConsumption(distance);
        }
        return result;
    }
}
