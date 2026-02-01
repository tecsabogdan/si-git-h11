package ro.scoalainformala.tema.attendee;

import org.junit.jupiter.api.Test;
import ro.scoalainformala.tema.gate.FestivalGate;
import ro.scoalainformala.tema.gate.MemoryFestivalGate;
import ro.scoalainformala.tema.ticket.TicketType;

import static org.junit.jupiter.api.Assertions.*;

class AttendeeTaskTest {

    @Test
    void attendeeTaskShouldAddTicketToGate() throws InterruptedException {
        FestivalGate gate = new MemoryFestivalGate();

        Thread attendee = new Thread(new AttendeeTask(TicketType.FULL, gate));
        attendee.start();
        attendee.join(500);

        assertFalse(gate.isEmpty(), "After attendee runs, gate should have at least one ticket");
    }
}