package cinema.patterns.factory;

import cinema.main.Ticket;
import cinema.main.Session;

public class VipTicket extends Ticket {
    public VipTicket(Session session, int row, int col, double price) {
        // VIP дорожчий на 50%
        super(session, row, col, price * 1.5);
    }

    @Override
    public void printTicketInfo() {
        System.out.println(" VIP квиток: ряд " + (row+1) + ", місце " + (col+1) +
                ", ціна: " + price + " грн");
    }
}