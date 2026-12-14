import java.util.Scanner;

public class W9ExO {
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

	private static int[] calculateSumInQuadrants(int[][] matrix,int squareMatrixSize){
		int[] sumInQuadrants = new int[4];
		boolean pairSize = squareMatrixSize % 2 == 0;
		int quadrantSize = squareMatrixSize/2;
		int startingRow = 0;
		int startingCol = 0;
		for(int quadrant = 0; quadrant < 4; quadrant++){
			switch(quadrant){
				case 1:
					startingCol = squareMatrixSize - quadrantSize ;

					break;
				case 2:
					startingCol = 0;
					startingRow = squareMatrixSize - quadrantSize;
					break;
				case 3:
					startingRow = startingCol = squareMatrixSize - quadrantSize;
					//devia ter feito uma variavel? o que lhe chamaria?
					break;
			}
//			System.out.println("startingCol:"+startingCol);
//			System.out.println("startingRow:"+startingRow);
//			System.out.println("hey");
			for (int row = startingRow; row < quadrantSize+startingRow; row++){
				for (int col = startingCol; col < quadrantSize+startingCol; col++){
					sumInQuadrants[quadrant] += matrix[row][col];
				}
			}

		}
		return sumInQuadrants;
	}

	private static void printSumInQuadrants(int[] sums){

		System.out.printf("[%d][%d]%n[%d][%d]%n",sums[0],sums[1],sums[2],sums[3]);
	}

	public static void main(String[] args){

		int squareMatrixSize = readIntInRange(MIN_INPUT_LINES,MAX_INPUT_LINES);

		int[][] inputMatrix = readMatrixInput(squareMatrixSize);

		int[] sumInQuadrants = calculateSumInQuadrants(inputMatrix,squareMatrixSize);

		printSumInQuadrants(sumInQuadrants);
	}
}
