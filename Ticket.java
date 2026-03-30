
class Ticket {
    private String ticketId;
    private String licensePlate;
    private ParkingSpot allocatedSpot;
    private long entryTime;
    private TicketStatus status;

    public Ticket(String licensePlate, ParkingSpot spot) {
        this.ticketId = java.util.UUID.randomUUID().toString();
        this.licensePlate = licensePlate;
        this.allocatedSpot = spot;
        this.entryTime = System.currentTimeMillis();
        this.status = TicketStatus.ACTIVE;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(long entryTime) {
        this.entryTime = entryTime;
    }

    public ParkingSpot getAllocatedSpot() {
        return allocatedSpot;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }
}