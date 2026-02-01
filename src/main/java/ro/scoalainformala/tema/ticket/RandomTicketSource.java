package ro.scoalainformala.tema.ticket;

import java.util.concurrent.ThreadLocalRandom;

public class RandomTicketSource implements TicketSource {

    @Override
    public TicketType nextTicket() {
        TicketType[] values = TicketType.values();
        return values[ThreadLocalRandom.current().nextInt(values.length)];
    }
}