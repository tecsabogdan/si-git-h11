package ro.scoalainformala.tema.gate;

import ro.scoalainformala.tema.ticket.TicketType;

import java.util.List;

public interface FestivalGate {

    void add(TicketType ticketType);
    boolean isEmpty();
    List<TicketType> drainAll();
}
