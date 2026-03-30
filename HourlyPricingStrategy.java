class HourlyPricingStrategy implements PricingStrategy {
    private static final double HOURLY_RATE = 10.0;

    @Override
    public double calculatePrice(Ticket ticket) {
        long durationMillis = System.currentTimeMillis() - ticket.getEntryTime();
        double hours = Math.ceil(durationMillis / (1000.0 * 60 * 60));
        return hours * HOURLY_RATE;
    }
}