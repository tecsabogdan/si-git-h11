package ro.scoalainformala.tema.attendee;

import org.junit.jupiter.api.Test;
import ro.scoalainformala.tema.gate.FestivalGate;
import ro.scoalainformala.tema.gate.MemoryFestivalGate;
import ro.scoalainformala.tema.ticket.TicketSource;
import ro.scoalainformala.tema.ticket.TicketType;

import static org.junit.jupiter.api.Assertions.*;

class AttendeeFactoryDefaultTest {

    @Test
    void createAttendeeShouldReturnNamedThread() {
        FestivalGate gate = new MemoryFestivalGate();
        TicketSource fixedSource = () -> TicketType.FULL;

        AttendeeFactory factory = new AttendeeFactoryDefault(fixedSource, gate);

        Thread t = factory.createAttendee(7);

        assertEquals("attendee-7", t.getName());
        assertNotNull(t);
    }
}