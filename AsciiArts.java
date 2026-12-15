import java.util.Scanner;
public class AsciiArt{
	public static void main(String...args){
	Scanner input = new Scanner(System.in);
	System.out.println("Enter a character or symbol: ");
	char Symbol = input.next().charAt(0);
	
	char [][] array = new char [9][10];
	for(int row = 0; row < array.length; row++){
		for(int col = 0; col < array[row].length; col++){
			array[row][col] = ' ';
		}
	}
	for(int index = 0; index < 10; index++){
		array[0][index] = Symbol;
	}
	
	for(int index = 0; index < 10; index++){
		array[1][index] = Symbol;
	}
	
	for(int index = 4; index < 6; index++){
		array[2][index] = Symbol;
	}
	
	for(int index = 4; index < 6; index++){
		array[3][index] = Symbol;
	}
	
	array[4][0] = Symbol;
	array[4][1] = Symbol;
	array[4][4] = Symbol;
	array[4][5] = Symbol;
	
	array[5][0] = Symbol;
	array[5][1] = Symbol;
	array[5][4] = Symbol;
	array[5][5] = Symbol;
	
	for(int index = 0; index < 6; index++){
		array[6][index] = Symbol;
	}
	
	for(int index = 0; index < 6; index++){
		array[7][index] = Symbol;
	}
	
	
	for(int row = 0; row < array.length; row++){
		for(int col = 0; col < array[row].length; col++){
			System.out.print(array[row][col]);
		}
		System.out.println();
	}
	}
}
