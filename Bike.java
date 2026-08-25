package VehicleRentalSys;

public class Bike extends  Vehicle{
    private  int engineCapacity;

    public Bike(int vehicleId, String brand, String model, double rentalPricePerDay, boolean available, int engineCapacity) {
        super(vehicleId, brand, model, rentalPricePerDay, available);
        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }


    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Engone Capacity : "+engineCapacity+" CC");
    }

    @Override
    double calculateRentalCost(int days) {
        return getRentalPricePerDay()*days+100;
    }
}
