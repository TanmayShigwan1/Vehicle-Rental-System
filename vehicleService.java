package VehicleRentalSys;

import java.util.ArrayList;

public class vehicleService {
    private ArrayList<Vehicle>vehicles=new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        this.vehicles.add(vehicle);
        System.out.println("Vehicle Added Successfully");
    }

    public  void  displayAllVehicle(){
        for(Vehicle vehicle : vehicles){
            vehicle.displayDetails();
        }
    }

    public  Vehicle  findVehicle(int vehicleId){
        for(Vehicle vehicle : vehicles){
            if(vehicle.getVehicleId() == vehicleId){
                return  vehicle;
            }
        }return  null;
    }

    public void removeVehicle(int vehicleId) {

        Vehicle vehicle = findVehicle(vehicleId);

        if (vehicle != null) {
            vehicles.remove(vehicle);
            System.out.println("Vehicle Removed Successfully");
        } else {
            System.out.println("Vehicle Not Found");
        }
    }


    public void displayAvailableVehicles() {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.isAvailable()) {
                vehicle.displayDetails();
            }
        }
    }





}
