package ro.scoalainformala.tema.attendee;

import ro.scoalainformala.tema.gate.FestivalGate;
import ro.scoalainformala.tema.ticket.TicketSource;

public class AttendeeFactoryDefault implements AttendeeFactory {

    private final TicketSource ticketSource;
    private final FestivalGate gate;

    public AttendeeFactoryDefault(TicketSource ticketSource, FestivalGate gate) {
        this.ticketSource = ticketSource;
        this.gate = gate;
    }

    @Override
    public Thread createAttendee(int index) {
        return new Thread(
                new AttendeeTask(ticketSource.nextTicket(), gate),
                "attendee-" + index
        );

    }
}