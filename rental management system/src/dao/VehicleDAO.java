package dao;

import model.Vehicle;
import java.util.List;

public interface VehicleDAO {
    boolean addVehicle(Vehicle v);
    List<Vehicle> getAllVehicles();
    Vehicle getVehicleByID(int id);
}
