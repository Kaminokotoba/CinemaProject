package cinema.patterns.factory;

import cinema.main.Session;
import cinema.main.Ticket;

public class TicketFactory {
    public static Ticket createTicket(String type, Session session, int row, int col) {
        double basePrice =  session.getBasePrice();

        if (type.equalsIgnoreCase("VIP")) {
            return new VipTicket(session, row, col, basePrice);
        } else {
            return new StandardTicket(session, row, col, basePrice);
        }
    }
}
