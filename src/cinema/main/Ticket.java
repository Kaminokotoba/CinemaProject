package cinema.main;

public abstract class Ticket {
    protected Session session;
    protected int row;
    protected int col;
    protected double price;

    public Ticket(Session session, int row, int col, double price) {
        this.session = session;
        this.row = row;
        this.col = col;
        this.price = price;
    }

    public abstract void printTicketInfo();

    public double getPrice() {
        return price;
    }
}