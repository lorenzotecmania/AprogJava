import java.util.Scanner;

public class W9ExK {

	static Scanner sc = new Scanner(System.in);

	private static int readNonNegativeInt() {
		int input;
		while (true) {
			if (sc.hasNextInt()) {
				input = sc.nextInt();
				if (input >= 0) {
					return input;
				}
			} else sc.next();
		}
	}

	private static int[] readUserInput(){

		int numOfInputs = readNonNegativeInt();
		int[] inputList = new int[numOfInputs];

		for (int i = 0; i < numOfInputs; i++){
			inputList[i] = readNonNegativeInt();
		}
		return inputList;
	}

	private static int[] removeRepeatedInputs (int[] inputList){
		int arrayLength = inputList.length;
		int[] tempUniqueList = new int[arrayLength];
		int uniqueCount = 0;

		for(int i = 0; i < arrayLength; i++){
			int currentNumber = inputList[i];
			boolean alreadyExists = false;

			for (int j = 0; j < uniqueCount && !alreadyExists; j++){
				if (currentNumber == tempUniqueList[j]){ alreadyExists = true; }
			}

			if (!alreadyExists){
				tempUniqueList[uniqueCount] = currentNumber;
				uniqueCount++;
			}
		}
		int[] inputListWithoutRepeats = new int[uniqueCount];
		for (int i = 0; i < uniqueCount; i++){
			inputListWithoutRepeats[i] = tempUniqueList[i];
		}
		return inputListWithoutRepeats;
	}

	public static void main(String[] args){
		int[] inputList = readUserInput();

		int[] inputListWithoutRepeats = removeRepeatedInputs(inputList);

		for (int input : inputListWithoutRepeats){ System.out.println(input);}
	}
}
