package ro.scoalainformala.tema.attendee;

import ro.scoalainformala.tema.gate.FestivalGate;
import ro.scoalainformala.tema.ticket.TicketType;

import java.util.concurrent.ThreadLocalRandom;

public class AttendeeTask implements Runnable{

    private final TicketType ticketType;
    private final FestivalGate gate;

    public AttendeeTask(TicketType ticketType, FestivalGate gate) {
        this.ticketType = ticketType;
        this.gate = gate;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(10, 60));
            gate.add(ticketType);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
