package VehicleRentalSys;

import java.util.ArrayList;

public class CustomerService {

    private ArrayList<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer Added Successfully");
    }

    public void displayAllCustomers() {
        for (Customer customer : customers) {
            customer.displayDetails();
        }
    }

    public Customer findCustomer(int customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }

        return null;
    }

    public void removeCustomer(int customerId) {

        Customer customer = findCustomer(customerId);

        if (customer != null) {
            customers.remove(customer);
            System.out.println("Customer Removed Successfully");
        } else {
            System.out.println("Customer Not Found");
        }
    }
}