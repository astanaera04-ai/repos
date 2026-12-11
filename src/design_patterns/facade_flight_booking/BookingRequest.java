package design_patterns.facade_flight_booking;

public record BookingRequest(String passengerName, String email, String flightNo,
                             SeatClass seatClass, PassengerType passengerType,
                             String promoCode, String cardToken) {
}
