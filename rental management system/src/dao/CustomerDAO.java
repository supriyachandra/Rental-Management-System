package dao;

import java.util.List;
import model.Customer;

public interface CustomerDAO{
    List<Customer> getAllCustomers();
    boolean addCustomer(Customer c);
}