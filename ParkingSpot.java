class ParkingSpot {
    private String spotId;
    private SpotType spotType;
    private boolean isFree;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.isFree = true;
    }

    public boolean assignVehicle(Vehicle vehicle) {
        if (!isFree) return false;
        this.parkedVehicle = vehicle;
        this.isFree = false;
        return true;
    }

    public void removeVehicle() {
        this.parkedVehicle = null;
        this.isFree = true;
    }

    public boolean isFree() { return isFree; }
    public SpotType getSpotType() { return spotType; }
}