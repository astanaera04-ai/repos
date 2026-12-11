package design_patterns.facade_flight_booking;

public enum PassengerType {
    ADULT(1.0), CHILD(0.5);

    private final double fareMultiplier;

    PassengerType(double fareMultiplier) {
        this.fareMultiplier = fareMultiplier;
    }

    public double fareMultiplier() {
        return fareMultiplier;
    }
}