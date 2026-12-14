import java.util.Scanner;
public class TicTacToe {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[][] board = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };

        char player = 'X';
        int position;
        int row;
        int column;
        int moves = 0;

        do {
           
            for (int index = 0; index < 3; index++) {
                for (int count = 0; count < 3; count++) {
                    System.out.print(board[index][count]);

                    if (count < 2) {
                        System.out.print(" | ");
                    }
                }
                System.out.println();

                if (index < 2) {
                    System.out.println("--+---+--");
                }
            }

         
            System.out.print("Player " + player + ", choose a position (1-9): ");
            position = input.nextInt();

         
            if (position < 1 || position > 9) {
                System.out.println("Invalid position. Try again.");
                continue;
            }

            
            row = (position - 1) / 3;
            column = (position - 1) % 3;

           
            if (board[row][column] == 'X' ||
                board[row][column] == 'O') {

                System.out.println("Position already taken. 
                Try again.");
                continue;
            }
            board[row][column] = player;
            moves++;

            if (player == 'X') {
                player = 'O';
            } else {
                player = 'X';
            }

        } while (moves < 9);

        System.out.println("\nFinal board:");
        for (int index = 0; index < 3; index++) {
            for (int count = 0; count < 3; count++) {
                System.out.print(board[index][count]);

                if (count < 2) {
                    System.out.print(" | ");
                }
            }
            System.out.println();

            if (index < 2) {
         `   System.out.println("--+---+--");
            }
        }
        System.out.println("Game over!");
    }
}
