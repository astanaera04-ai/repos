package design_patterns.facade_flight_booking;

public record Ticket(String ticketId, String passengerName, String flightNo,
                     String seatId, double amountPaid, String transactionId) {
}
