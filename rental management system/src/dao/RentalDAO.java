package dao;

import java.util.List;
import model.Rental;

public interface RentalDAO {
    boolean addRental(Rental rental);
    // Rental getRentalById(int id);
    List<Rental> getAllRentals();
    // boolean updateRental(Rental rental);
    // boolean deleteRental(int id);
}
