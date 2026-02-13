import autopark.AutoparkManagmentSystem;
import autopark.drivers.CarDriver;
import autopark.drivers.Driver;
import autopark.vehicles.Bus;
import autopark.vehicles.Car;
import autopark.vehicles.Truck;
import autopark.vehicles.Vehicle;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void write(String text){
        try (FileWriter fileWriter = new FileWriter("Output.txt", true)){
            fileWriter.write(text);
            fileWriter.write(System.lineSeparator());
            fileWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Vehicle vehicle = new Bus("310", "A061AC", "GAZ", 1998, 12);
        Vehicle truck = new Truck("S50", "A110PO", "Volvo", 2019, 12d);
        Car car = new Car("Es200", "E071AC", "Lexus", 2015, 5);
        AutoparkManagmentSystem autoparkManagmentSystem = new AutoparkManagmentSystem();
        autoparkManagmentSystem.addVehicle(vehicle);
        autoparkManagmentSystem.addVehicle(truck);
        autoparkManagmentSystem.addVehicle(car);
        Set<String> driverCategories = new HashSet<>();
        driverCategories.add("B");
        driverCategories.add("C");
        Driver driver = new CarDriver(driverCategories, "12345", "Mark", "Frozen", 5);
        autoparkManagmentSystem.addDriver(driver);
        autoparkManagmentSystem.assignVehicle(driver, car, "2000-10-01");
        System.out.println(autoparkManagmentSystem.getAvailableVehicle());
        System.out.println(car.getVehicleDetails());
        autoparkManagmentSystem.releaseVehicle(driver, car, "2000-10-10");
        write(car.getVehicleDetails());

    }
}