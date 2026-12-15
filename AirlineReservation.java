import java.util.Scanner;
public class AirlineReservationSystem {

    static Scanner input = new Scanner(System.in);

    static String[] flightNumbers = {
            "SC101",
            "SC202",
            "SC303"
    };

    static String[] destinations = {
            "Abuja",
            "Port Harcourt",
            "Enugu"
    };

    static char[][][] seats = new char[3][][];


    public static void initializeSeats() {

        seats[0] = new char[4][4];
        seats[1] = new char[5][4];
        seats[2] = new char[6][4];

        for (int flight = 0; flight < seats.length; flight++) {

            for (int row = 0; row < seats[flight].length; row++) {

                for (int seat = 0; seat < seats[flight][row].length; seat++) {

                    seats[flight][row][seat] = 'O';

                }
            }
        }
    }


    public static void displayFlights() {

        System.out.println("\n====================================");
        System.out.println("          FLIGHTS FROM LAGOS");
        System.out.println("====================================");

        for (int i = 0; i < flightNumbers.length; i++) {

            System.out.println(
                    (i + 1) + ". " +
                    destinations[i] + " " +
                    flightNumbers[i]
            );
        }
    }

    public static void displaySeats(int flightIndex) {

        System.out.println("\nFlight: " + flightNumbers[flightIndex]);
        System.out.println("Destination: " + destinations[flightIndex]);

        System.out.println();

        System.out.print("     ");

        for (int seat = 0; seat < seats[flightIndex][0].length; seat++) {

            System.out.print((seat + 1) + "  ");
        }

        System.out.println();

        for (int row = 0; row < seats[flightIndex].length; row++) {

            System.out.print("Row " + (row + 1) + " ");

            for (int seat = 0; seat < seats[flightIndex][row].length; seat++) {

                System.out.print(seats[flightIndex][row][seat] + "  ");
            }

            System.out.println();
        }
    }


    // Reserve a seat
    public static void reserveSeat() {

        displayFlights();

        System.out.print("\nChoose your destination: ");
        int choice = input.nextInt();

        // Validate destination selection
        if (choice < 1 || choice > flightNumbers.length) {

            System.out.println("Invalid destination selection!");
            return;
        }

        // Convert user choice to array index
        int flightIndex = choice - 1;

        // Display selected flight seats
        displaySeats(flightIndex);

        System.out.print("\nEnter row number: ");
        int row = input.nextInt();

        System.out.print("Enter seat number: ");
        int seat = input.nextInt();

        // Validate row and seat numbers
        if (row < 1 || row > seats[flightIndex].length ||
                seat < 1 || seat > seats[flightIndex][0].length) {

            System.out.println("Invalid row or seat number!");
            return;
        }

        // Convert user input to array indexes
        int rowIndex = row - 1;
        int seatIndex = seat - 1;

        // Check whether seat is available
        if (seats[flightIndex][rowIndex][seatIndex] == 'X') {

            System.out.println("Sorry, this seat is already reserved!");

        } else {

            // Reserve the seat
            seats[flightIndex][rowIndex][seatIndex] = 'X';

            System.out.println("\nSeat reserved successfully!");

            // Display updated seating arrangement
            displaySeats(flightIndex);
        }
    }


    // Main method
    public static void main(String[] args) {

        // Initialize all seating arrangements
        initializeSeats();

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("       AIRLINE RESERVATION SYSTEM");
            System.out.println("====================================");

            System.out.println("1. View all flights");
            System.out.println("2. View flight seating arrangement");
            System.out.println("3. Reserve a seat");
            System.out.println("4. Exit");

            System.out.print("\nChoose an option: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:

                    displayFlights();
                    break;

                case 2:

                    displayFlights();

                    System.out.print("\nChoose a flight: ");
                    int flightChoice = input.nextInt();

                    if (flightChoice >= 1 &&
                            flightChoice <= flightNumbers.length) {

                        displaySeats(flightChoice - 1);

                    } else {

                        System.out.println("Invalid flight selection!");
                    }

                    break;

                case 3:

                    reserveSeat();
                    break;

                case 4:

                    System.out.println("Thank you for using our airline system!");
                    break;

                default:

                    System.out.println("Invalid option. Try again.");
            }

        } while (choice != 4);

    }
}
