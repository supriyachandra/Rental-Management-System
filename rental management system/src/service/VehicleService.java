package service;

import dao.VehicleDAO;
import dao.VehicleDAOImpl;
import model.Vehicle;
import java.util.List;

public class VehicleService {
    private VehicleDAO vehicleDao= new VehicleDAOImpl();

    public boolean addVehicle(Vehicle v){
        if (v.getPricePerDay() <=0){
            System.out.println("Invalid Price!");
            return false;
        }
        return vehicleDao.addVehicle(v);
    }

    public List<Vehicle> getAllVehicles(){
        return vehicleDao.getAllVehicles();
    }

    public Vehicle getVehicleByID(int v_id){
        if(vehicleDao.getVehicleByID(v_id) == null){
            System.out.println("No Vehicle found by that ID");
        }
        return vehicleDao.getVehicleByID(v_id);
    }
}
