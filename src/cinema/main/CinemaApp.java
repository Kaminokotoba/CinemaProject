package cinema.main;

import cinema.user.Customer;
import cinema.patterns.factory.TicketFactory;
import cinema.exceptions.SeatAlreadyBookedException;

public class CinemaApp {
    public static void main(String[] args) {
        Film film = new Film("Щось 2", "Фантастика", 165);
        Hall hall = new Hall(1, 5, 8);
        Session session = new Session(film, hall, "18:30", 150);

        Customer user = new Customer("Ання");

        try {
            user.bookSeat(session, 1, 2);
            Ticket ticket1 = TicketFactory.createTicket("STANDARD", session, 1, 2);
            ticket1.printTicketInfo();

            user.bookSeat(session, 2, 4);
            Ticket ticket2 = TicketFactory.createTicket("VIP", session, 2, 4);
            ticket2.printTicketInfo();

            user.bookSeat(session, 1, 2);
            Ticket ticket3 = TicketFactory.createTicket("STANDARD", session, 1, 2);
            ticket1.printTicketInfo();

        } catch (SeatAlreadyBookedException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        session.showAvailableSeats();
    }
}