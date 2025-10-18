package cinema.main;

public class Hall {
    private int number;
    private int rows;
    private int cols;

    public Hall(int number, int rows, int cols) {
        this.number = number;
        this.rows = rows;
        this.cols = cols;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
}