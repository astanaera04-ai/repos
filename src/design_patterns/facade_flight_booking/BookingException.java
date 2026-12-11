package design_patterns.facade_flight_booking;

public class BookingException extends RuntimeException {
    public BookingException(String message, Throwable cause) {
        super(message, cause);
    }

    public BookingException(String message) {
        super(message);
    }
}