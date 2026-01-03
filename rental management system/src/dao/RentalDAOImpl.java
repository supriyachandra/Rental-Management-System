package dao;

import model.Rental;
import java.sql.*;
// import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RentalDAOImpl implements RentalDAO {

    @Override
    public boolean addRental(Rental rental) {
        String sql = "INSERT INTO rental(customerId, vehicleId, startDate, endDate, totalCost) VALUES(?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, rental.getCustomerId());
            ps.setInt(2, rental.getVehicleId());
            ps.setDate(3, Date.valueOf(rental.getStartDate()));
            ps.setDate(4, Date.valueOf(rental.getEndDate()));
            ps.setDouble(5, rental.getTotalCost());

            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); }

        return false;
    }


    @Override
    public List<Rental> getAllRentals() {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT * FROM rental";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                rentals.add(new Rental(
                    rs.getInt("rentalId"),
                    rs.getInt("customerId"),
                    rs.getInt("vehicleId"),
                    rs.getDate("startDate").toLocalDate(),
                    rs.getDate("endDate").toLocalDate(),
                    rs.getDouble("totalCost")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return rentals;
    }
}
