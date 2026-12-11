import java.util.Scanner;

public class W9ExN {

	static Scanner sc = new Scanner(System.in);

	static final int MAX_INPUT_LINES = 20;
	static final int MIN_INPUT_LINES = 2;

	private static int readIntInRange(int minInput, int maxInput) {
		int userInput;

		while (true) {
			if (sc.hasNextInt()) {
				userInput = sc.nextInt();
				if (userInput >= minInput && userInput <= maxInput) {
					return userInput;
				}
			} else {
				sc.next();
			}
		}
	}
	private static int[][] readMatrixInput(int size){
		int[][] inputMatrix = new int[size][size];
		for (int row = 0; row < size; row++){
			for (int col = 0; col < size; col++){
				inputMatrix[row][col] =
			}
		}
	}

	public static void main(String[] args){

		int SquareMatrixInputSize = readIntInRange(MIN_INPUT_LINES,MAX_INPUT_LINES);


	}
}
