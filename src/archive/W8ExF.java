import java.util.Scanner;

public class W8ExF {
	static Scanner sc = new Scanner(System.in);

	static final int NUM_OF_BANK_RATES = 6;

	private static double readDouble() {
		double input;

		while (true) {
			if (sc.hasNextDouble()) {
				input = sc.nextDouble();
				return input;
			} else {
				sc.next();
			}
		}
	}

	private static double readNonNegativeDouble() {
		double input;

		while (true) {
			if (sc.hasNextInt()) {
				input = sc.nextInt();
				if (input >= 0) {
					return input;
				}
			} else {
				sc.next();
			}
		}
	}

	private static double[] readBankRates(){
		double[] bankRateList = new double[NUM_OF_BANK_RATES];
		for (int i = 0; i < NUM_OF_BANK_RATES; i++){
			bankRateList[i] = readDouble();
		}
		return bankRateList;
	}

	private static double calculateFinalDeposit(double[] bankRateList, double deposit){
		double finalDeposit = deposit;

		for(int i = 0; i < NUM_OF_BANK_RATES; i++){
			finalDeposit += finalDeposit*bankRateList[i];
		}

		return finalDeposit;
	}

	public static void main(String[] args){
		double[] bankRateList = readBankRates();
		double initialDeposit = readNonNegativeDouble();

		double finalDeposit = calculateFinalDeposit(bankRateList,initialDeposit);

		System.out.printf("final value=%.2f%n",finalDeposit);
	}
}