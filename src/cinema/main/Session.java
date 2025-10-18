package cinema.main;

import cinema.exceptions.SeatAlreadyBookedException;

public class Session {
    private Film film;
    private Hall hall;
    private String time;
    private double price;
    private boolean[][] seats;

    public Session(Film film, Hall hall, String time, double price) {
        this.film = film;
        this.hall = hall;
        this.time = time;
        this.price = price;
        this.seats = new boolean[hall.getRows()][hall.getCols()];
    }

    public void bookSeat(int row, int col) throws SeatAlreadyBookedException {
        if (seats[row][col]) {
            throw new SeatAlreadyBookedException("Місце вже заброньоване!");
        }
        seats[row][col] = true;
        System.out.println("Місце (" + (row + 1) + "," + (col + 1) + ") заброньовано.");
    }

    public void showAvailableSeats() {
        System.out.println("\nСхема місць для фільму \"" + film.getTitle() + "\" (" + time + "):");
        for (int i = 0; i < hall.getRows(); i++) {
            for (int j = 0; j < hall.getCols(); j++) {
                System.out.print(seats[i][j] ? "[X]" : "[ ]");
            }
            System.out.println();
        }
    }
    public double getBasePrice() {
        return price;
    }
}