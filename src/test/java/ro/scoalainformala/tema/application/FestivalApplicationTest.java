package ro.scoalainformala.tema.application;

import org.junit.jupiter.api.Test;
import ro.scoalainformala.tema.attendee.AttendeeFactory;
import ro.scoalainformala.tema.attendee.AttendeeFactoryDefault;
import ro.scoalainformala.tema.gate.FestivalGate;
import ro.scoalainformala.tema.gate.MemoryFestivalGate;
import ro.scoalainformala.tema.stats.StatisticPrinter;
import ro.scoalainformala.tema.stats.StatisticTask;
import ro.scoalainformala.tema.ticket.TicketSource;
import ro.scoalainformala.tema.ticket.TicketType;

import static org.junit.jupiter.api.Assertions.*;

class FestivalApplicationTest {

    @Test
    void appShouldRunAndStopCleanly() throws InterruptedException {
        FestivalGate gate = new MemoryFestivalGate();

        TicketSource fixedSource = () -> TicketType.FULL;
        AttendeeFactory factory = new AttendeeFactoryDefault(fixedSource, gate);

        StatisticPrinter noOpPrinter = s -> {
        };
        StatisticTask statsTask = new StatisticTask(gate, noOpPrinter, 20);

        Application app = new FestivalApplication(factory, statsTask, 100);

        assertDoesNotThrow(app::run);
    }
}