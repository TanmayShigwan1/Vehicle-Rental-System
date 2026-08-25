package VehicleRentalSys;

public abstract class Vehicle {
    private  int vehicleId;
    private  String Brand;
    private  String  Model;
    private  double rentalPricePerDay;
    private  boolean available;

    public Vehicle(int vehicleId, String brand, String model, double rentalPricePerDay, boolean available) {
        this.vehicleId = vehicleId;
        Brand = brand;
        Model = model;
        this.rentalPricePerDay = rentalPricePerDay;
        this.available = available;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getBrand() {
        return Brand;
    }

    public void setBrand(String brand) {
        Brand = brand;
    }

    public String getModel() {
        return Model;
    }

    public void setModel(String model) {
        Model = model;
    }

    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public void setRentalPricePerDay(double rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    void displayDetails() {
        System.out.println("Vehicle ID : " + vehicleId);
        System.out.println("Brand : " + Brand);
        System.out.println("Model : " + Model);
        System.out.println("Rental Price Per Day : " + rentalPricePerDay);
        System.out.println("Available : " + available);
    }


    abstract  double calculateRentalCost(int days);




}
