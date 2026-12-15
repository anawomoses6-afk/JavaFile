import java.util.Scanner;
public class SevenSegment{
	public static void main(String...args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter a binary number: ");
		String userInput = input.nextLine();
		
		String [][] array = new String[5][4];
		
		for(int row = 0; row < 5; row++){
			for(int col = 0; col < 4; col++){
				array[row][col] = " ";
			}
		}
		int length = userInput.length();
		char a, b, c, d, e, f, g;
		a = userInput.charAt(length -1);
		b = userInput.charAt(length -2);
		c = userInput.charAt(length -3);
		d = userInput.charAt(length -4);
		e = userInput.charAt(length -5);
		f = userInput.charAt(length -6);
		g = userInput.charAt(length -7);
		
		if(a == '1'){
			array[0][0] = "#";
			array[0][1] = "#";
			array[0][2] = "#";
			array[0][3] = "#";
		}
		if(b == '1'){
			array[0][3] = "#";
			array[1][3] = "#";
			array[2][3] = "#";
		}
		if(c == '1'){
			array[2][3] = "#";
			array[3][3] = "#";
			array[4][3] = "#";
		}
		if(d == '1'){
			array[4][0] = "#";
			array[4][1] = "#";
			array[4][2] = "#";
			array[4][3] = "#";
		}
		if(e == '1'){
			array[2][0] = "#";
			array[3][0] = "#";
			array[4][0] = "#";
		}
		if(f == '1'){
			array[0][0] = "#";
			array[1][0] = "#";
			array[2][0] = "#";
			
		}
		if(g == '1'){
			array[2][0] = "#";
			array[2][1] = "#";
			array[2][2] = "#";
			array[2][3] = "#";
		}
		for(int row = 0; row < 5; row++){
			for(int col = 0; col < 4; col++){
				System.out.print(array[row][col]);
			}
			System.out.println();
		}
	}
}
