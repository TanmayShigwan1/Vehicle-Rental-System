package VehicleRentalSys;

public class Rental {

    private int rentalId;
    private Customer customer;
    private Vehicle vehicle;
    private int numberOfDays;
    private double totalAmount;
    private String status;

    public Rental(int rentalId, Customer customer, Vehicle vehicle,
                  int numberOfDays, String status) {

        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.numberOfDays = numberOfDays;
        this.totalAmount = vehicle.calculateRentalCost(numberOfDays);
        this.status = status;
    }

    public int getRentalId() {
        return rentalId;
    }

    public void setRentalId(int rentalId) {
        this.rentalId = rentalId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public void setNumberOfDays(int numberOfDays) {
        this.numberOfDays = numberOfDays;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayDetails() {
        System.out.println("Rental ID : " + rentalId);
        System.out.println("Customer : " + customer.getName());
        System.out.println("Vehicle : " + vehicle.getBrand() + " " + vehicle.getModel());
        System.out.println("Number of Days : " + numberOfDays);
        System.out.println("Total Amount : " + totalAmount);
        System.out.println("Status : " + status);
    }
}