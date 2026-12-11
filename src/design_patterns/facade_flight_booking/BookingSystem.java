package design_patterns.facade_flight_booking;

public record BookingSystem(FlightBookingFacade booking, BookingReportFacade reports) {
}