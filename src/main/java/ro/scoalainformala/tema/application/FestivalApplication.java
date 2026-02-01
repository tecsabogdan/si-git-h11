package ro.scoalainformala.tema.application;

import ro.scoalainformala.tema.attendee.AttendeeFactory;
import ro.scoalainformala.tema.stats.StatisticTask;

import java.util.ArrayList;
import java.util.List;

public class FestivalApplication implements Application{

    private final AttendeeFactory attendeeFactory;
    private final StatisticTask statisticsTask;
    private final int attendeesCount;

    public FestivalApplication(AttendeeFactory attendeeFactory,
                               StatisticTask statisticsTask,
                               int attendeesCount) {
        this.attendeeFactory = attendeeFactory;
        this.statisticsTask = statisticsTask;
        this.attendeesCount = attendeesCount;
    }

    @Override
    public void run() throws InterruptedException {
        Thread statsThread = new Thread(statisticsTask, "festival-stats");
        statsThread.start();

        List<Thread> attendees = new ArrayList<>();

        for (int i = 0; i < attendeesCount; i++) {
            Thread t = attendeeFactory.createAttendee(i);
            attendees.add(t);
            t.start();
            Thread.sleep(5);
        }

        for (Thread t : attendees) {
            t.join();
        }

        statisticsTask.processOnce();
        statisticsTask.stop();

        statsThread.interrupt();
        statsThread.join(200);
    }

}