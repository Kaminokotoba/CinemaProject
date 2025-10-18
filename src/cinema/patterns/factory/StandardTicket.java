package cinema.patterns.factory;

import cinema.main.Ticket;
import cinema.main.Session;

public class StandardTicket extends Ticket {
    public StandardTicket(Session session, int row, int col, double price) {
        super(session, row, col, price);
    }

    @Override
    public void printTicketInfo() {
        System.out.println("Стандартний квиток: ряд " + (row+1) + ", місце " + (col+1) +
                ", ціна: " + price + " грн");
    }
}