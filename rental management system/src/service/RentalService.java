package service;

import java.util.List;

import dao.RentalDAO;
import dao.RentalDAOImpl;
import dao.VehicleDAOImpl;
import model.Rental;
import model.Vehicle;

public class RentalService {

    private RentalDAO rentalDAO = new RentalDAOImpl();
    private VehicleDAOImpl vehicleDAO = new VehicleDAOImpl();

    // Create rental + auto-cost calculation
    public boolean createRental(Rental rental) {

        Vehicle vehicle= vehicleDAO.getVehicleByID(rental.getVehicleId());
        if(vehicle==null){
            System.out.println("vehicle not found");
            return false;
        }

        //calculate total cost
        double cost= rental.CalculateCost(vehicle.getPricePerDay());
        rental.setTotalCost(cost);
        
        return rentalDAO.addRental(rental);
    }

    public List<Rental> getAllRentals() {
        return rentalDAO.getAllRentals();
    }
}
