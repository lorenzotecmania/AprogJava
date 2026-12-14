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
				inputMatrix[row][col] = readIntInRange(0, Integer.MAX_VALUE);
			}
		}
		return inputMatrix;
	}

//	private static void printMatrixDiagonals(int[][] inputMatrix,int squareMatrixInputSize){
//
//		int numOfElements = 1;
//		int linesToPrint = (2 * squareMatrixInputSize)-1;
//		for (int lines = 0; lines < linesToPrint; lines++){
//			for (int col = squareMatrixInputSize-numOfElements; col < squareMatrixInputSize; col++){
//				for(int row = 0; row < numOfElements; row++){
//
//					System.out.print("["+inputMatrix[row][col]+"]");
//				}
//			}
//			System.out.println();
//			if (numOfElements < squareMatrixInputSize) {numOfElements++;}
//			else {numOfElements--;}
//		}
//	}
	private static void printMatrixDiagonals(int[][] inputMatrix,int squareMatrixInputSize){

		int numOfElements = 1;
		int linesToPrint = (2 * squareMatrixInputSize)-1;
		int row,col;

		for (int lines = 0; lines < linesToPrint; lines++){
			if (lines < squareMatrixInputSize){
				row = 0;
				col = squareMatrixInputSize - numOfElements;
			}else {
				col = 0;
				row = squareMatrixInputSize - numOfElements;
			}
			for (int elements = 0; elements < numOfElements; elements++) {

				System.out.print("[" + inputMatrix[row][col] + "]");
//				if (col < squareMatrixInputSize && row < numOfElements) {
//					System.out.print("[" + inputMatrix[row][col] + "]");
//				}
				row++;
				col++;

			}
			if (lines < squareMatrixInputSize-1) {
				numOfElements++;
			} else {
				numOfElements--;
			}
			System.out.println();
		}
	}

	public static void main(String[] args){

		int squareMatrixInputSize = readIntInRange(MIN_INPUT_LINES,MAX_INPUT_LINES);

		int[][] inputMatrix = readMatrixInput(squareMatrixInputSize);

		printMatrixDiagonals(inputMatrix,squareMatrixInputSize);

//		for (int row = 0; row < inputMatrix.length; row++){
//			for (int col = 0; col < inputMatrix.length; col++){
//				System.out.println(inputMatrix[row][col]);
//			}
//		}
	}
}
