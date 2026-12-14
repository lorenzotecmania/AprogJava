import java.util.Scanner;

public class W9ExM {
	static Scanner sc = new Scanner(System.in);

	static final int MAX_ARRAY_SIZE = 1000;

	private static int readInt() {
		int input;
		while (true) {
			if (sc.hasNextInt()) {
				input = sc.nextInt();

				return input;
			} else sc.next();
		}
	}

	private static int[] readInputs(){
		int[] tempInputs = new int[MAX_ARRAY_SIZE];
		int input;
		int inputCounter = 0;
		do{
			input = readInt();
			if (input >= 0){
				tempInputs[inputCounter] = input;
				inputCounter++;
			}
		}while(input >= 0 && inputCounter < MAX_ARRAY_SIZE);

		int[] inputs = new int[inputCounter];
		for (int i = 0; i < inputCounter; i++){
			inputs[i] = tempInputs[i];
		}

		return inputs;
	}

	private static int[] findNumOfUniqueDigits(int[] inputs) {
		int numOfInputs = inputs.length;
		int[] uniqueDigitCounts = new int[numOfInputs];

		for (int i = 0; i < numOfInputs; i++) {
			int[] uniqueDigits = new int[10];
			int count = 0;
			int num = inputs[i];

			do {
				int digit = num % 10;
				boolean isUnique = true;

				for (int k = 0; k < count && isUnique; k++) {
					if (uniqueDigits[k] == digit) {
						isUnique = false;
					}
				}
				if (isUnique) {
					uniqueDigits[count] = digit;
					count++;
				}
				num /= 10;
			} while (num > 0);

			uniqueDigitCounts[i] = count;
		}

		return uniqueDigitCounts;
	}
	private static void printOutput(int[] inputs, int[] numOfUniqueDigits){
		for (int i = 0; i < inputs.length; i++){
			System.out.println(inputs[i]+":"+numOfUniqueDigits[i]);
		}
	}

	public static void main(String[] args){

		int[] inputs = readInputs();
		int[] numOfUniqueDigits = findNumOfUniqueDigits(inputs);
		printOutput(inputs,numOfUniqueDigits);
	}
}
