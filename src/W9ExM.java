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

	private static int findNumOfUniqueDigits(int[] inputs){
		int numOfInputs = inputs.length;
		int[] uniqueDigits = new int[numOfInputs];
		int digit, uniqueDigitCounter;

		for (int i = 0; i < numOfInputs; i++){
			uniqueDigitCounter = 0;
			if (inputs[i] != 0) {

				for (int k = inputs[i]; k > 0; k /= 10) {
					digit = k % 10;

				}
			}else{ uniqueDigitCounter = 1; }
		}
		return uniqueDigitCounter;
	}

	public static void main(String[] args){

		int[] inputs = readInputs();
	}
}
