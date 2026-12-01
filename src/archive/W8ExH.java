import java.util.Objects;
import java.util.Scanner;

public class W8ExH {
	static Scanner sc = new Scanner(System.in);

	private static int readInt() {
		int input;
		while (true) {
			if (sc.hasNextInt()) {
				input = sc.nextInt();
				return input;
			} else sc.next();
		}
	}


	private static int[] makeInputNumberArray(int arrayLength){
		int[] inputNumberArray = new int[arrayLength];
		for (int i = 0; i < arrayLength; i++){
			inputNumberArray[i] = readInt();
		}
		return inputNumberArray;
	}

	private static int[] shiftArrayElements(int[] inputNumberArray, String command) {
		if (inputNumberArray.length <= 1) {
			return inputNumberArray;
		}

		int tempElementValue;
		switch (command) {
			case "right":
				tempElementValue = inputNumberArray[inputNumberArray.length - 1];
				for (int i = inputNumberArray.length - 1; i > 0; i--) {
					inputNumberArray[i] = inputNumberArray[i - 1];
				}
				inputNumberArray[0] = tempElementValue;
				break;

			case "left":
				tempElementValue = inputNumberArray[0];
				for (int i = 1; i < inputNumberArray.length; i++) {
					inputNumberArray[i - 1] = inputNumberArray[i];
				}
				inputNumberArray[inputNumberArray.length - 1] = tempElementValue;
				break;
		}
		return inputNumberArray;
	}

	private static void printShiftedArray(int[] shiftedArray){
		for(int element : shiftedArray){
			System.out.printf("[%d]",element);
		}
		System.out.println();
	}

	public static void main(String[] args){
		int arrayLength = readInt();
		int[] inputNumberArray = makeInputNumberArray(arrayLength);
		boolean run = true;
		while (run) {
			String command = sc.next();
			if (Objects.equals(command, "left") || Objects.equals(command, "right")) {
				int[] shiftedArray = shiftArrayElements(inputNumberArray, command);
				printShiftedArray(shiftedArray);
			}else if (Objects.equals(command, "exit")) run = false;
		}
		System.out.println();
	}
}

