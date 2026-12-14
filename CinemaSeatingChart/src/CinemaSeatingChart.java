import java.util.Scanner;
public class CinemaSeatingChart {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char[][] seats = new char[4][5];

        for (int row = 0; row < 4; row++) {
            for (int seat = 0; seat < 5; seat++) {
                seats[row][seat] = 'O';
            }
        }

        int choice;

        do {

            System.out.println("\n===== CINEMA SEATING MANAGEMENT =====");
            System.out.println("1. Display Seating Chart");
            System.out.println("2. Reserve a Seat");
            System.out.println("3. Display Available Seats by Row");
            System.out.println("4. Display Available Seats by Column");
            System.out.println("5. Check a Specific Row");
            System.out.println("6. Check a Specific Column");
            System.out.println("7. Display Seat Summary");
            System.out.println("8. Cancel Reservation");
            System.out.println("9. Exit");

            System.out.print("Choose an option: ");
            choice = input.nextInt();
            switch (choice) {

                case 1:
                    displaySeats(seats);
                    break;

                case 2:
                    System.out.print("Enter row number (1-4): ");
                    int row = input.nextInt();

                    System.out.print("Enter seat number (1-5): ");
                    int seat = input.nextInt();

                    if (row < 1 || row > 4 || seat < 1 || seat > 5) {
                        System.out.println("Invalid row or seat number.");
                    } else if (seats[row - 1][seat - 1] == 'X') {
                        System.out.println("Sorry, that seat is already occupied.");
                    } else {
                        seats[row - 1][seat - 1] = 'X';
                        System.out.println("Seat reserved successfully!");
                    }

                    displaySeats(seats);
                    break;

                case 3:
                    System.out.println("\nAVAILABLE SEATS BY ROW");

                    for (int r = 0; r < 4; r++) {

                        int available = 0;

                        System.out.print("Row " + (r + 1) + ": ");

                        for (int s = 0; s < 5; s++) {

                            System.out.print(seats[r][s] + " ");

                            if (seats[r][s] == 'O') {
                                available++;
                            }
                        }

                        System.out.println("- " + available + " available");
                    }
                    break;

                case 4:
                    System.out.println("\nAVAILABLE SEATS BY COLUMN");
                    for (int s = 0; s < 5; s++) {

                        int available = 0;

                        System.out.print("Column " + (s + 1) + ": ");

                        for (int r = 0; r < 4; r++) {
                            System.out.print(seats[r][s] + " ");

                            if (seats[r][s] == 'O') {
                                available++;
                            }
                        }

                        System.out.println("- " + available + " available");
                    }
                    break;

                case 5:
                    System.out.print("Enter row number (1-4): ");
                    int selectedRow = input.nextInt();

                    if (selectedRow < 1 || selectedRow > 4) {
                        System.out.println("Invalid row number.");
                    } else {

                        int available = 0;

                        System.out.print("Seats in Row " + selectedRow + ": ");

                        for (int s = 0; s < 5; s++) {

                            System.out.print(seats[selectedRow - 1][s] + " ");

                            if (seats[selectedRow - 1][s] == 'O') {
                                available++;
                            }
                        }

                        System.out.println("\nAvailable seats: " + available);
                    }
                    break;

                case 6:
                    System.out.print("Enter column number (1-5): ");
                    int selectedColumn = input.nextInt();

                    if (selectedColumn < 1 || selectedColumn > 5) {
                        System.out.println("Invalid column number.");
                    } else {

                        int available = 0;

                        System.out.print("Seats in Column " + selectedColumn + ": ");

                        for (int r = 0; r < 4; r++) {

                            System.out.print(seats[r][selectedColumn - 1] + " ");

                            if (seats[r][selectedColumn - 1] == 'O') {
                                available++;
                            }
                        }

                        System.out.println("\nAvailable seats: " + available);
                    }
                    break;

                case 7:
                    int occupied = 0;
                    int available = 0;

                    for (int r = 0; r < 4; r++) {
                        for (int s = 0; s < 5; s++) {

                            if (seats[r][s] == 'X') {
                                occupied++;
                            } else {
                                available++;
                            }
                        }
                    }

                    System.out.println("\n===== SEAT SUMMARY =====");
                    System.out.println("Total Seats: 20");
                    System.out.println("Occupied Seats: " + occupied);
                    System.out.println("Available Seats: " + available);
                    break;

                case 8:
                    System.out.print("Enter row number (1-4): ");
                    int cancelRow = input.nextInt();

                    System.out.print("Enter seat number (1-5): ");
                    int cancelSeat = input.nextInt();

                    if (cancelRow < 1 || cancelRow > 4 ||
                            cancelSeat < 1 || cancelSeat > 5) {

                        System.out.println("Invalid row or seat number.");

                    } else if (seats[cancelRow - 1][cancelSeat - 1] == 'O') {

                        System.out.println("This seat is already available.");

                    } else {

                        seats[cancelRow - 1][cancelSeat - 1] = 'O';
                        System.out.println("Reservation cancelled successfully!");
                    }

                    displaySeats(seats);
                    break;

                case 9:
                    System.out.println("Thank you for using the Cinema Seating System.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }

        } while (choice != 9);

        input.close();
    }

    public static void displaySeats(char[][] seats) {

        System.out.println("\n===== CINEMA SEATING CHART =====");

        for (int row = 0; row < seats.length; row++) {

            System.out.print("Row " + (row + 1) + ": ");

            for (int seat = 0; seat < seats[row].length; seat++) {

                System.out.print(seats[row][seat] + " ");
            }

            System.out.println();
        }
    }
}
