package ro.scoalainformala.tema.gate;

import org.junit.jupiter.api.Test;
import ro.scoalainformala.tema.ticket.TicketType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MemoryFestivalGateTest {

    @Test
    void addAndDrainAllShouldEmptyGate() {
        FestivalGate gate = new MemoryFestivalGate();

        gate.add(TicketType.FULL);
        gate.add(TicketType.FREE_PASS);

        assertFalse(gate.isEmpty());

        List<TicketType> drained = gate.drainAll();
        assertEquals(2, drained.size());
        assertTrue(gate.isEmpty());
    }

    @Test
    void drainAllOnEmptyGateReturnsEmptyList() {
        FestivalGate gate = new MemoryFestivalGate();

        assertTrue(gate.isEmpty());
        assertTrue(gate.drainAll().isEmpty());
    }
}