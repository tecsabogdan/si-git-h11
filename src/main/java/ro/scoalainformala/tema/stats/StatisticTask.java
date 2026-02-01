package ro.scoalainformala.tema.stats;

import ro.scoalainformala.tema.gate.FestivalGate;
import ro.scoalainformala.tema.ticket.TicketType;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class StatisticTask implements Runnable{

    private final FestivalGate gate;
    private final StatisticPrinter printer;
    private final long intervalMillis;

    private final TicketStatistics stats = new TicketStatistics();
    private final AtomicBoolean running = new AtomicBoolean(true);

    public StatisticTask(FestivalGate gate,
                         StatisticPrinter printer,
                         long intervalMillis) {
        this.gate = gate;
        this.printer = printer;
        this.intervalMillis = intervalMillis;
    }

    public void stop() {
        running.set(false);
    }

    public int processOnce() {
        if (gate.isEmpty()) return 0;

        List<TicketType> batch = gate.drainAll();
        stats.addAll(batch);
        printer.print(stats);
        return batch.size();
    }

    @Override
    public void run() {
        try {
            while (running.get()) {
                Thread.sleep(intervalMillis);
                processOnce();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public TicketStatistics getStats() {
        return stats;
    }
}