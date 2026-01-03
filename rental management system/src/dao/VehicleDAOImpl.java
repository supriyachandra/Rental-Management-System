package dao;


import model.Vehicle;
import java.sql.*;
import java.util.*;

public class VehicleDAOImpl implements VehicleDAO{
    
    @Override
    public boolean addVehicle(Vehicle v){
        try (Connection con= DBConnection.getConnection()){
            String sql= "INSERT INTO vehicle (brand, model, pricePerDay, available) VALUES (?, ?, ?, ?)";
            PreparedStatement ps= con.prepareStatement(sql);
            // ps.setInt(1, v.getVehicleId());
            ps.setString(1, v.getBrand());
            ps.setString(2, v.getModel());
            ps.setDouble(3, v.getPricePerDay());
            ps.setBoolean(4, v.getAvailable());

            return ps.executeUpdate()> 0;

        }catch(Exception e){
            System.out.println("Add Vehicle Error: "+ e.getMessage());
        }
        return false;
    }

    public List<Vehicle> getAllVehicles(){
        List<Vehicle> list= new ArrayList<>();
        try(Connection con= DBConnection.getConnection()){
            String sql= "SELECT * FROM VEHICLE";
            PreparedStatement ps= con.prepareStatement(sql);
            ResultSet rs= ps.executeQuery();

            while(rs.next()){
                Vehicle v= new Vehicle(
                        rs.getInt("vehicleId"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getDouble("pricePerDay"),
                        rs.getBoolean("available")
                );
                list.add(v);
            }
        }catch (Exception e){
             System.out.println("Fetch Error: " + e.getMessage());
        }
        return list;
    }

    @Override
    public Vehicle getVehicleByID(int id){
        String sql= "SELECT * FROM VEHICLE WHERE VEHICLEID = ?";
        Vehicle v= null;
        try(Connection conn= DBConnection.getConnection();
        PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                v= new Vehicle
                (rs.getInt("vehicleId"),
                rs.getString("brand"),
                rs.getString("model"),
                rs.getDouble("pricePerDay"),
                rs.getBoolean("available")
            );
        }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

        return v;
    }

}
