package dao;

import java.util.List;
import java.util.ArrayList;
import java.sql.*;
import model.Customer;

public class CustomerDAOImpl implements CustomerDAO{
    @Override
    public boolean addCustomer(Customer c) {
        try(Connection con= DBConnection.getConnection()){
            String sql= "INSERT INTO customer (name, phone) VALUES (?, ?)";
            PreparedStatement ps= con.prepareStatement(sql);
            //ps.setInt(1, c.getCustomerId());
            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());

            return ps.executeUpdate()>0;

        }catch(Exception e){
            System.out.println("Error inserting customer- "+ e.getMessage());
            return false;
        }
    }

    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> list= new ArrayList<>();
        try(Connection con= DBConnection.getConnection()){
            String sql= "SELECT * FROM CUSTOMER";
            PreparedStatement ps= con.prepareStatement(sql);
            ResultSet rs= ps.executeQuery();

            while(rs.next()){
                Customer c = new Customer(
                    rs.getInt("customerId"),
                    rs.getString("name"),
                    rs.getString("phone")
                );
                list.add(c);
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return list;
    }
    
}
