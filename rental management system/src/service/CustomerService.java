package service;

import dao.CustomerDAO;
import dao.CustomerDAOImpl;
import model.Customer;
import java.util.List;

public class CustomerService {
    private CustomerDAO customerDao= new CustomerDAOImpl();

    public boolean addCustomer(Customer c){
        if(c.getPhone().length()!=10){
            System.out.println("Phone number must be a 10 digit number");
            return false;
        }
        return customerDao.addCustomer(c);
    }

    public List<Customer> getAllCustomers(){
        return customerDao.getAllCustomers();
    }
}
