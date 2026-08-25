package VehicleRentalSys;

public class Car extends Vehicle{
    private  int noOfDoors;

    public Car(int vehicleId, String brand, String model, double rentalPricePerDay, boolean available, int noOfDoors) {
        super(vehicleId, brand, model, rentalPricePerDay, available);
        this.noOfDoors = noOfDoors;
    }

    public int getNoOfDoors() {
        return noOfDoors;
    }

    public void setNoOfDoors(int noOfDoors) {
        this.noOfDoors = noOfDoors;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("No of Doors : "+noOfDoors);
    }

    @Override
    double calculateRentalCost(int days) {
        return getRentalPricePerDay() * days;
    }


}
