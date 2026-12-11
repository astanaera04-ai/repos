package design_patterns.facade_flight_booking;

public class NotificationService {

    public void sendConfirmation(String email, Ticket ticket) {
        System.out.println("  [notify] confirmation for " + ticket.ticketId() + " -> " + email);
    }

    public void sendCancellation(String email, Ticket ticket) {
        System.out.println("  [notify] cancellation of " + ticket.ticketId() + " -> " + email);
    }
}