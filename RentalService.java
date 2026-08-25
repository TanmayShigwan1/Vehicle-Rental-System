package VehicleRentalSys;

import java.util.ArrayList;

public class RentalService {

    private ArrayList<Rental> rentals = new ArrayList<>();

    private int nextRentalId = 1001;

    public void rentVehicle(Customer customer, Vehicle vehicle, int numberOfDays) {

        if (vehicle == null) {
            System.out.println("Vehicle Not Found");
            return;
        }

        if (!vehicle.isAvailable()) {
            System.out.println("Vehicle is not available");
            return;
        }

        if (numberOfDays <= 0) {
            System.out.println("Number of days must be greater than 0");
            return;
        }

        Rental rental = new Rental(
                nextRentalId++,
                customer,
                vehicle,
                numberOfDays,
                "ACTIVE"
        );

        rentals.add(rental);

        vehicle.setAvailable(false);

        System.out.println("Vehicle Rented Successfully");
        rental.displayDetails();
    }

    public void displayAllRentals() {

        for (Rental rental : rentals) {
            rental.displayDetails();
            System.out.println("-------------------------");
        }
    }

    public Rental findRental(int rentalId) {

        for (Rental rental : rentals) {

            if (rental.getRentalId() == rentalId) {
                return rental;
            }
        }

        return null;
    }

    public void returnVehicle(int rentalId) {

        Rental rental = findRental(rentalId);

        if (rental != null) {

            rental.getVehicle().setAvailable(true);
            rental.setStatus("COMPLETED");

            System.out.println("Vehicle Returned Successfully");

        } else {

            System.out.println("Rental Not Found");
        }
    }
}