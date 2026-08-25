package VehicleRentalSys;

public class Truck extends  Vehicle{
    private double loadCapacity;

    public Truck(int vehicleId, String brand, String model, double rentalPricePerDay, boolean available, double loadCapacity) {
        super(vehicleId, brand, model, rentalPricePerDay, available);
        this.loadCapacity = loadCapacity;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }


    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Load Capacity : "+loadCapacity);

    }

    @Override
    double calculateRentalCost(int days) {
        return getRentalPricePerDay()* days+500;
    }
}
