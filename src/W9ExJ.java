import java.util.Scanner;

public class W9ExJ {
	static Scanner sc = new Scanner(System.in);

	private static String readValidName(){
		String input;
		while (true){
			input = sc.nextLine().trim();
			if (!input.isEmpty() && !input.matches(".*\\d.*"))
				return input;
		}
	}



	public static void main(String[] args){

	}
}
