package main;

import java.time.LocalDate;
import java.util.Scanner;

import service.CustomerService;
import service.RentalService;
import service.VehicleService;
import model.Vehicle;
import model.Customer;
import model.Rental;


public class Main {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        VehicleService vService= new VehicleService();
        CustomerService cService= new CustomerService();
        RentalService rService= new RentalService();

        while(true){
            System.out.println("1. Add new Vehicle");
            System.out.println("2. View All Vehicles");
            System.out.println("3. View Vehicle by ID");
            System.out.println("4. Add new Customer");
            System.out.println("5. View all Customers");
            System.out.println("6. Create a rental");
            System.out.println("7. View all Rentals");
            System.out.println("8. Exit");
            System.out.print("Choose: ");

            int choice= sc.nextInt();
            sc.nextLine();
            
            switch(choice){
                case 1:
                    // System.out.println("Vehicle ID: ");
                    // int id= sc.nextInt();
                    // sc.nextLine();

                    System.out.print("Brand: ");
                    String brand = sc.nextLine();

                    System.out.print("Model: ");
                    String model = sc.nextLine();

                    System.out.print("Price Per Day: ");
                    double price = sc.nextDouble();

                    Vehicle v= new Vehicle(brand, model, price, true);

                    if(vService.addVehicle(v)){
                        System.out.println("Vehicle added!");
                    }
                    else{
                        System.out.println("Error adding Vehicle object");
                    }
                    break;

                case 2:
                    for (Vehicle vehicle: vService.getAllVehicles()){
                        System.out.println(vehicle);
                    }
                    break;

                case 3:
                    System.out.println("Enter vehicle ID to search: ");
                    int v_id= sc.nextInt();
                    Vehicle get_v= vService.getVehicleByID(v_id);
                    System.out.println(get_v);
                    break;

                case 4:
                    // System.out.println("Customer ID: ");
                    // int c_id= sc.nextInt();
                    // sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone Number: ");
                    String phone = sc.nextLine();

                    Customer c= new Customer(name, phone);

                    if(cService.addCustomer(c)){
                        System.out.println("Customer added successfully");
                    }
                    else{
                        System.out.println("Error adding customer");
                    }
                    break;

                case 5:
                    for(Customer customer: cService.getAllCustomers()){
                        System.out.println(customer);
                    }
                    break;

                case 6:
                    // System.out.println("Rental ID: ");
                    // int r_id= sc.nextInt();
                    // sc.nextLine();

                    System.out.print("Customer ID: ");
                    int cr_id = sc.nextInt();

                    System.out.print("Vehicle ID: ");
                    int vr_id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Start Date (YYYY-MM-DD): ");
                    LocalDate start = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter End Date (YYYY-MM-DD): ");
                    LocalDate end= LocalDate.parse(sc.nextLine());

                    Rental r= new Rental();
                    r.setCustomerId(cr_id);
                    r.setVehicleId(vr_id);
                    r.setStartDate(start);
                    r.setEndDate(end);

                    boolean created= rService.createRental(r);
                    if(created){
                        System.out.println("Rental Created Successfully!");
                    }
                    else{
                        System.out.println("Error in creating Rental");
                    }
                    break;

                
                case 7:
                    System.out.println("List Of Rentals: ");
                    System.out.println(rService.getAllRentals());
                    break;

                case 8:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}
