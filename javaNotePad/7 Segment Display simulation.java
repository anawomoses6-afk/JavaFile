import java.util.Scanner;
public class ByteToSevenSegment {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String choice = "yes";
        while (choice.equalsIgnoreCase("yes")) {

            System.out.println("Enter an 8-bit binary value:");
            String binary = input.nextLine();

            boolean A = binary.charAt(1) == '1';
            boolean B = binary.charAt(2) == '1';
            boolean C = binary.charAt(3) == '1';
            boolean D = binary.charAt(4) == '1';
            boolean E = binary.charAt(5) == '1';
            boolean F = binary.charAt(6) == '1';
            boolean G = binary.charAt(7) == '1';

            char[][] display = new char[5][4];

            for (int row = 0; row < 5; row++) {
                for (int column = 0; column < 4; column++) {
                    display[row][column] = ' ';
                }
            }

            if (A) {
                display[0][0] = '#';
                display[0][1] = '#';
                display[0][2] = '#';
                display[0][3] = '#';
            }

  
            if (B) {
                display[1][3] = '#';
            }

  
            if (C) {
                display[3][3] = '#';
            }

            if (D) {
                display[4][0] = '#';
                display[4][1] = '#';
                display[4][2] = '#';
                display[4][3] = '#';
            }

            if (E) {
                display[3][0] = '#';
            }

            if (F) {
                display[1][0] = '#';
            }

            if (G) {
                display[2][0] = '#';
                display[2][1] = '#';
                display[2][2] = '#';
                display[2][3] = '#';
            }

            System.out.println("\nSeven-Segment Display:");

            for (int row = 0; row < 5; row++) {
                for (int column = 0; column < 4; column++) {
                    System.out.print(display[row][column]);
                }
                System.out.println();
            }

            System.out.println("\nDo you want to continue? (yes/no)");
            choice = input.nextLine();
        }
    }
}
