package ro.scoalainformala.tema.stats;

import org.junit.jupiter.api.Test;
import ro.scoalainformala.tema.gate.FestivalGate;
import ro.scoalainformala.tema.gate.MemoryFestivalGate;
import ro.scoalainformala.tema.ticket.TicketType;

import static org.junit.jupiter.api.Assertions.*;

class StatisticTaskTest {

    @Test
    void processOnceShouldDoNothingWhenGateIsEmpty() {
        FestivalGate gate = new MemoryFestivalGate();
        StatisticPrinter noOpPrinter = s -> {
        };

        StatisticTask task = new StatisticTask(gate, noOpPrinter, 100);

        int processed = task.processOnce();

        assertEquals(0, processed);
        assertEquals(0, task.getStats().getTotal());
        assertEquals(0, task.getStats().getCount(TicketType.FULL));
    }

    @Test
    void processOnceShouldDrainGateAndUpdateStatistics() {
        FestivalGate gate = new MemoryFestivalGate();
        StatisticPrinter noOpPrinter = s -> {
        };

        StatisticTask task = new StatisticTask(gate, noOpPrinter, 100);

        gate.add(TicketType.FULL);
        gate.add(TicketType.FULL);
        gate.add(TicketType.FULL_VIP);
        gate.add(TicketType.ONE_DAY_VIP);

        int processed = task.processOnce();

        assertEquals(4, processed);
        assertTrue(gate.isEmpty(), "Gate must be empty after drain");

        assertEquals(4, task.getStats().getTotal());
        assertEquals(2, task.getStats().getCount(TicketType.FULL));
        assertEquals(1, task.getStats().getCount(TicketType.FULL_VIP));
        assertEquals(1, task.getStats().getCount(TicketType.ONE_DAY_VIP));
        assertEquals(0, task.getStats().getCount(TicketType.FREE_PASS));
        assertEquals(0, task.getStats().getCount(TicketType.ONE_DAY));
    }
}