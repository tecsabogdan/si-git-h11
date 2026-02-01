package ro.scoalainformala.tema;


import ro.scoalainformala.tema.application.Application;
import ro.scoalainformala.tema.application.FestivalApplication;
import ro.scoalainformala.tema.attendee.AttendeeFactory;
import ro.scoalainformala.tema.attendee.AttendeeFactoryDefault;
import ro.scoalainformala.tema.gate.FestivalGate;
import ro.scoalainformala.tema.gate.MemoryFestivalGate;
import ro.scoalainformala.tema.stats.ConsoleStatisticPrinter;
import ro.scoalainformala.tema.stats.StatisticPrinter;
import ro.scoalainformala.tema.stats.StatisticTask;
import ro.scoalainformala.tema.ticket.RandomTicketSource;
import ro.scoalainformala.tema.ticket.TicketSource;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        FestivalGate gate = new MemoryFestivalGate();

        TicketSource ticketSource = new RandomTicketSource();
        StatisticPrinter printer = new ConsoleStatisticPrinter();

        StatisticTask statisticTask = new StatisticTask(gate, printer, 5000);

        AttendeeFactory attendeeFactory = new AttendeeFactoryDefault(ticketSource, gate);

        Application app = new FestivalApplication(attendeeFactory, statisticTask, 100);
        app.run();
    }
}