package VehicleRentalSys;

public class Main {

    public static void main(String[] args) {

        // =========================
        // SERVICES
        // =========================

        vehicleService vehicleService = new vehicleService();
        CustomerService customerService = new CustomerService();
        RentalService rentalService = new RentalService();


        // =========================
        // VEHICLES
        // =========================

        Vehicle car = new Car(
                101,
                "Toyota",
                "Camry",
                2000,
                true,
                4
        );

        Vehicle bike = new Bike(
                102,
                "Honda",
                "CBR",
                500,
                true,
                150
        );

        Vehicle truck = new Truck(
                103,
                "Tata",
                "407",
                5000,
                true,
                5.0
        );


        // Add vehicles

        vehicleService.addVehicle(car);
        vehicleService.addVehicle(bike);
        vehicleService.addVehicle(truck);


        // =========================
        // DISPLAY ALL VEHICLES
        // =========================

        System.out.println("\n===== ALL VEHICLES =====");

        vehicleService.displayAllVehicle();


        // =========================
        // CUSTOMERS
        // =========================

        Customer tanmay = new Customer(
                1,
                "Tanmay Shigwan",
                "9876543210",
                "tanmay@gmail.com"
        );

        Customer tejas = new Customer(
                2,
                "Tejas Shigwan",
                "9876543211",
                "tejas@gmail.com"
        );


        // Add customers

        customerService.addCustomer(tanmay);
        customerService.addCustomer(tejas);


        // =========================
        // DISPLAY CUSTOMERS
        // =========================

        System.out.println("\n===== ALL CUSTOMERS =====");

        customerService.displayAllCustomers();


        // =========================
        // AVAILABLE VEHICLES
        // =========================

        System.out.println("\n===== AVAILABLE VEHICLES =====");

        vehicleService.displayAvailableVehicles();


        // =========================
        // RENT CAR
        // =========================

        System.out.println("\n===== RENT CAR =====");

        rentalService.rentVehicle(
                tanmay,
                car,
                3
        );


        // =========================
        // AVAILABLE VEHICLES
        // AFTER RENTAL
        // =========================

        System.out.println("\n===== AVAILABLE AFTER RENTAL =====");

        vehicleService.displayAvailableVehicles();


        // =========================
        // ALL RENTALS
        // =========================

        System.out.println("\n===== ALL RENTALS =====");

        rentalService.displayAllRentals();


        // =========================
        // FIND VEHICLE
        // =========================

        System.out.println("\n===== FIND VEHICLE =====");

        Vehicle foundVehicle = vehicleService.findVehicle(102);

        if (foundVehicle != null) {
            foundVehicle.displayDetails();
        } else {
            System.out.println("Vehicle Not Found");
        }


        // =========================
        // FIND CUSTOMER
        // =========================

        System.out.println("\n===== FIND CUSTOMER =====");

        Customer foundCustomer = customerService.findCustomer(1);

        if (foundCustomer != null) {
            foundCustomer.displayDetails();
        } else {
            System.out.println("Customer Not Found");
        }


        // =========================
        // RETURN VEHICLE
        // =========================

        System.out.println("\n===== RETURN VEHICLE =====");

        rentalService.returnVehicle(1001);


        // =========================
        // AVAILABLE AFTER RETURN
        // =========================

        System.out.println("\n===== AVAILABLE AFTER RETURN =====");

        vehicleService.displayAvailableVehicles();


        // =========================
        // ALL RENTALS
        // =========================

        System.out.println("\n===== FINAL RENTALS =====");

        rentalService.displayAllRentals();
    }
}