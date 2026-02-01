package ro.scoalainformala.tema.gate;

import ro.scoalainformala.tema.ticket.TicketType;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class MemoryFestivalGate implements FestivalGate{

    private final Queue<TicketType> queue = new ConcurrentLinkedQueue<>();

    @Override
    public void add(TicketType ticketType) {
        queue.add(ticketType);
    }

    @Override
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    @Override
    public List<TicketType> drainAll() {
        List<TicketType> result = new ArrayList<>();
        TicketType t;
        while ((t = queue.poll()) != null) {
            result.add(t);
        }
        return result;
    }
}
