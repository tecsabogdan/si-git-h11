package ro.scoalainformala.tema.stats;

import ro.scoalainformala.tema.ticket.TicketType;

import java.util.EnumMap;
import java.util.List;

public class TicketStatistics {

    private final EnumMap<TicketType, Integer> counts =
            new EnumMap<>(TicketType.class);
    private int total = 0;

    public TicketStatistics() {
        for (TicketType t : TicketType.values()) {
            counts.put(t, 0);
        }
    }

    public void addAll(List<TicketType> tickets) {
        for (TicketType t : tickets) {
            counts.put(t, counts.get(t) + 1);
            total++;
        }
    }

    public int getTotal() {
        return total;
    }

    public int getCount(TicketType type) {
        return counts.get(type);
    }
}
