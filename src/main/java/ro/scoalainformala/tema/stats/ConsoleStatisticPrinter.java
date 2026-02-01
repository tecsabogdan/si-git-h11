package ro.scoalainformala.tema.stats;

import ro.scoalainformala.tema.ticket.TicketType;

public class ConsoleStatisticPrinter implements StatisticPrinter{
    @Override
    public void print(TicketStatistics stats) {
        System.out.println(stats.getTotal() + " people entered");
        System.out.println(stats.getCount(TicketType.FULL) + " full tickets");
        System.out.println(stats.getCount(TicketType.FREE_PASS) + " free passes");
        System.out.println(stats.getCount(TicketType.FULL_VIP) + " full VIP");
        System.out.println(stats.getCount(TicketType.ONE_DAY) + " one-day");
        System.out.println(stats.getCount(TicketType.ONE_DAY_VIP) + " one-day VIP");
        System.out.println();
    }
}