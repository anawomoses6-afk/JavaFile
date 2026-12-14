public class Movie {

    private int movieId;
    private String movieName;
    private int screenNumber;
    private int numberOfRows;
    private int seatsPerRow;
    private int[][] seats;

    public Movie(int movieId, String movieName, int screenNumber,
                 int numberOfRows, int seatsPerRow) {

        this.movieId = movieId;
        this.movieName = movieName;
        this.screenNumber = screenNumber;
        this.numberOfRows = numberOfRows;
        this.seatsPerRow = seatsPerRow;

        seats = new int[numberOfRows][seatsPerRow];
    }
}