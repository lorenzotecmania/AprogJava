import java.util.Scanner;

// avg, max, min, num

public class Z_Repeated_Code {
	static Scanner sc = new Scanner(System.in);


	public static void main(String[] args){


	}
}
System.out.printf("%.1f%n",x);
static final int A = 5;

private static int readIntInRange(int minInput, int maxInput){
	int userInput;

	do{ userInput = sc.nextInt();
	} while(userInput < minInput || userInput > maxInput);

	return userInput;
}
private static int readNonNegativeInt() {
	int input;
	do input = sc.nextInt();
	while (input < 0);
	return input;
}

private static String readValidName(){
	String input;
	while (true){
		input = sc.nextLine().trim();
		if (!input.isEmpty() && !input.matches(".*\\d.*")) {
			return input;
		}
	}
}

private static double readNonNegativeDouble(){

}

// UPGRADES PEOPLE, UPGRADES

private static int readIntInRange(int minInput, int maxInput) {
	int userInput;

	while (true) {
		if (sc.hasNextInt()) {
			userInput = sc.nextInt();
			if (userInput >= minInput && userInput <= maxInput) {
				return userInput;
			}
			System.out.println("Number out of range (" + minInput + " to " + maxInput + "). Try again:");
		} else {
			System.out.println("Invalid input. Please enter a whole number:");
			sc.next(); // discard the invalid letter/symbol
		}
	}
}

private static int readNonNegativeInt() {
	int input;

	while (true) {
		if (sc.hasNextInt()) {
			input = sc.nextInt();
			if (input >= 0) {
				return input;
			}
			System.out.println("Number must be 0 or greater. Try again:");
		} else {
			System.out.println("Invalid input. Please enter a whole number:");
			sc.next(); // discard the invalid letter/symbol
		}
	}
}

// NO MESSAGE VERSION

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

private static double readNonNegativeDouble() {
	double input;
	while (true) {
		if (sc.hasNextDouble()) {
			input = sc.nextDouble();
			sc.nextLine();
			if (input >= 0) {
				return input;
			}
		} else { sc.next(); }
	}
}





