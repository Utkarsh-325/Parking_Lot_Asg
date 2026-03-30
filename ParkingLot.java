import java.util.List;

class ParkingLot {
    private List<ParkingSpot> parkingSpots; // In a real system, this might be grouped by Level
    private PricingStrategy pricingStrategy;

    // Dependency Injection
    public ParkingLot(List<ParkingSpot> parkingSpots, PricingStrategy pricingStrategy) {
        this.parkingSpots = parkingSpots;
        this.pricingStrategy = pricingStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        SpotType requiredSpot = getSpotTypeForVehicle(vehicle.getType());

        for (ParkingSpot spot : parkingSpots) {
            if (spot.isFree() && spot.getSpotType() == requiredSpot) {
                spot.assignVehicle(vehicle);
                return new Ticket(vehicle.getLicensePlate(), spot);
            }
        }
        throw new RuntimeException("Parking Lot is Full for this vehicle type.");
    }

    public double unparkVehicle(Ticket ticket) {
        ParkingSpot spot = ticket.getAllocatedSpot();
        spot.removeVehicle(); // Free up the spot

        ticket.setStatus(TicketStatus.PAID);
        return pricingStrategy.calculatePrice(ticket); // Calculate the fee
    }

    // Helper method to map vehicle size to spot size
    private SpotType getSpotTypeForVehicle(VehicleType type) {
        switch (type) {
            case MOTORCYCLE: return SpotType.MOTORCYCLE;
            case CAR: return SpotType.COMPACT;
            case TRUCK: return SpotType.LARGE;
            default: return SpotType.COMPACT;
        }
    }
}