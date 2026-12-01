import java.util.Scanner;

public class W8ExG {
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
	public static void main(String[] args){
		int numOfIntegers = readInt();
		int[] integers = new int[numOfIntegers];
		for (int i = 0; i < numOfIntegers; i++){
			integers[i] = readInt();
		}
		for (int i = numOfIntegers-1; i >= 0; i--){
			System.out.println(integers[i]);
		}

	}
}