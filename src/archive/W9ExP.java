import java.util.Scanner;

public class W9ExP {
	static Scanner sc = new Scanner(System.in);

	static final int MAX_INPUT = 100000000;
	static final int MIN_INPUT = 0;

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

	private static long calculateFactorial(int n){
		long result = 1;
		for (int i = 2; i <= n; i++){
			result *= i;
		}
		return result;
	}

	private static int[] makeDigitArray(int digit){
		if (digit == 0){
			return new int[1];
		}
		int numOfDigits = 0;
		for (int i = digit; i > 0; i /= 10){
			numOfDigits++;
		}

		int[] digitArray = new int[numOfDigits];
		for (int i = digit, j = numOfDigits-1; i > 0; i /= 10, j--){
			digitArray[j] = i % 10;
		}
		return digitArray;
	}

	private static long findSumOfFactorialsOfDigitsGreaterThenX (int[] factorials, int n, int x){
		long sumOfFactorials;
		long result = 0;
		for (int i = 0; i <= n; i++){
			sumOfFactorials = 0;
			int[] digitArray = makeDigitArray(i);
			for (int j = 0; j < digitArray.length; j++){
				sumOfFactorials += factorials[digitArray[j]];
			}
			if (sumOfFactorials > x) {
				result++;
			}
		}
		return result;

	}

	public static void main(String[] args){
		int firstInput = readIntInRange(MIN_INPUT,MAX_INPUT);
		int secondInput = readIntInRange(MIN_INPUT,MAX_INPUT);

		int[] factorials = new int[10];
		for (int i = 0; i < 10; i++) {
			factorials[i] = (int) calculateFactorial(i);
		}

		long result = findSumOfFactorialsOfDigitsGreaterThenX(factorials,firstInput,secondInput);
		System.out.println(result);
	}
}
