import java.util.Arrays;
public class Movie {

    private int id;
    private String movieName;
    private int price;
    private int rows;
    private int seatsPerRow;
    private boolean[][] seats;

    public Movie(int id, String movieName, int price, int rows, int seatsPerRow) {

        if (rows <= 0) {
            throw new IllegalArgumentException("Number of rows must be greater than zero");
        }
        if (seatsPerRow <= 0) {
            throw new IllegalArgumentException("Seats per row must be greater than zero");
        }
        this.id = id;
        this.movieName = movieName;
        this.price = price;
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
        seats = new boolean[rows][seatsPerRow];
    }

    public int getId() {
        return id;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public int getPrice() {
        return price;
    }

    public int getTotalSeats() {
        return rows * seatsPerRow;
    }

    public int getAvailableSeats() {
        int availableSeats = 0;

        for (int row = 0; row < rows; row++) {
            for (int seat = 0; seat < seatsPerRow; seat++) {

                if (!seats[row][seat]) {
                    availableSeats++;
                }
            }
        }

        return availableSeats;
    }

    public boolean isSeatAvailable(int row, int seat) {

        validateSeat(row, seat);

        return !seats[row - 1][seat - 1];
    }

    public void reserveSeat(int row, int seat) {

        validateSeat(row, seat);

        if (!isSeatAvailable(row, seat)) {
            throw new IllegalStateException("Seat is already reserved");
        }

        seats[row - 1][seat - 1] = true;
    }

    private void validateSeat(int row, int seat) {

        if (row < 1 || row > rows || seat < 1 || seat > seatsPerRow) {
            throw new IllegalArgumentException("Invalid seat number");
        }
    }
}