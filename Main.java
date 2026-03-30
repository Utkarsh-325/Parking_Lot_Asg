import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Setup the Parking Spots
        List<ParkingSpot> spots = new ArrayList<>();
        spots.add(new ParkingSpot("C1", SpotType.COMPACT));
        spots.add(new ParkingSpot("C2", SpotType.COMPACT));
        spots.add(new ParkingSpot("L1", SpotType.LARGE));
        spots.add(new ParkingSpot("M1", SpotType.MOTORCYCLE));

        // 2. Define the Pricing Strategy
        PricingStrategy hourlyPricing = new HourlyPricingStrategy();

        // 3. Initialize the Parking Lot
        ParkingLot parkingLot = new ParkingLot(spots, hourlyPricing);
        System.out.println("--- Parking Lot is Open ---");

        try {
            // 4. Vehicles arrive
            Vehicle myCar = new Car("XYZ-789");
            Vehicle myMotorcycle = new Motorcycle("MOTO-1");

            // 5. Park the vehicles
            System.out.println("\nAttempting to park Car...");
            Ticket carTicket = parkingLot.parkVehicle(myCar);
            System.out.println("Car parked successfully in spot type: " + carTicket.getAllocatedSpot().getSpotType());

            System.out.println("\nAttempting to park Motorcycle...");
            Ticket motoTicket = parkingLot.parkVehicle(myMotorcycle);
            System.out.println("Motorcycle parked successfully.");

            // Simulate a tiny bit of time passing
            Thread.sleep(1500);

            // 6. Vehicles leave and pay
            System.out.println("\nCar is leaving...");
            double carFee = parkingLot.unparkVehicle(carTicket);
            System.out.println("Car unparked. Total fee charged: $" + carFee);

            System.out.println("\nMotorcycle is leaving...");
            double motoFee = parkingLot.unparkVehicle(motoTicket);
            System.out.println("Motorcycle unparked. Total fee charged: $" + motoFee);

            // 7. Testing an edge case (Parking when full)
            System.out.println("\n--- Testing Edge Case ---");
            Vehicle car2 = new Car("ABC-111");
            Vehicle car3 = new Car("ABC-222");

            parkingLot.parkVehicle(car2); // Takes the last COMPACT spot
            System.out.println("Car 2 parked.");

            // This should throw our RuntimeException because all COMPACT spots are taken
            parkingLot.parkVehicle(car3);

        } catch (Exception e) {
            System.out.println("System Alert: " + e.getMessage());
        }
    }
}