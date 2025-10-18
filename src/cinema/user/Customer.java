package cinema.user;

import cinema.main.Session;
import cinema.exceptions.SeatAlreadyBookedException;

public class Customer extends User {
    public Customer(String name) {
        super(name);
    }

    public void bookSeat(Session session, int row, int col) throws SeatAlreadyBookedException {
        System.out.println(name + " бронює місце...");
        session.bookSeat(row, col);
    }
}