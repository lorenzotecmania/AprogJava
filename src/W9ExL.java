import java.util.Scanner;

public class W9ExL {
	static Scanner sc = new Scanner(System.in);

	final static int ARRAY_MAX_SIZE = 31;

	static int inputCounter = 0;

	private static int readInt() {
		int input;
		while (true) {
			if (sc.hasNextInt()) {
				input = sc.nextInt();
				return input;

			} else sc.next();
		}
	}

	private static int[] readUserInput() {
		int[] tempUserInputList = new int[ARRAY_MAX_SIZE];
		int inputCounter = 0;
		int input;

		do {
			input = readInt();
			if (input > 0) {
				tempUserInputList[inputCounter] = input;
				inputCounter++;
			}
		} while (input > 0 && inputCounter < ARRAY_MAX_SIZE);

		int[] userInputList = new int[inputCounter];
		for (int i = 0; i < inputCounter; i++) {
			userInputList[i] = tempUserInputList[i];
		}
		return userInputList;
	}

	private static int[] findNumsLargerThanNeighbours(int[] userInputs){
		int arrayLength = userInputs.length;
		int foundCounter = 0;
		int[] numsLargerThanNeighbours = new int[arrayLength];
		for (int i = 1; i < arrayLength-1; i++){
			if (userInputs[i] > userInputs[i-1] && userInputs[i] < userInputs[i+1]){
				numsLargerThanNeighbours[foundCounter] = userInputs[i];
				foundCounter++;
			}
		}
		return numsLargerThanNeighbours;
	}

	private static void printNonNegativeNumsInArray(int[] numArray){
		for (int num : numArray){
			System.out.println(num);
		}
	}
	// something is wrong here
	public static void main(String[] args){

		int[] userInputs = readUserInput();

		int[] numsLargerThanNeighbours = findNumsLargerThanNeighbours(userInputs);

		printNonNegativeNumsInArray(numsLargerThanNeighbours);
	}
}





















