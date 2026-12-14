import java.util.Scanner;

public class W9ExJ {
	static Scanner sc = new Scanner(System.in);

	static final int MAX_ARRAY_LENGTH = 100;
	static final int NUM_OF_TOP_EMPLOYEES_SHOWN = 3;


	private static String readValidName(){
		String input;
		while (true){
			input = sc.nextLine().trim();
			if (!input.isEmpty() && !input.matches(".*\\d.*"))
				return input;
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

	private static int readEmployees(String[] employeeNames, double[] employeeSalaries) {
		int employeeCount = 0;
		String employeeName = readValidName();

		while (employeeCount < MAX_ARRAY_LENGTH && !employeeName.equalsIgnoreCase("END")) {
			employeeNames[employeeCount] = employeeName;
			employeeSalaries[employeeCount] = readNonNegativeDouble();
			employeeCount++;

			if (employeeCount < MAX_ARRAY_LENGTH) {
				employeeName = readValidName();
			}
		}

		return employeeCount;
	}

	private static void sortEmployeesBySalary(String[] employeeNames, double[] employeeSalaries, int employeeCount){
		for (int i = 0; i < employeeCount-1; i++){
			for (int j = i+1; j < employeeCount; j++){
				boolean candidateIsBetter = (employeeSalaries[j] > employeeSalaries[i]) ||
						(employeeSalaries[j] == employeeSalaries[i] && employeeNames[j].compareTo(employeeNames[i]) < 0);
				if (candidateIsBetter){
					double tempSalary = employeeSalaries[i];
					employeeSalaries[i] = employeeSalaries[j];
					employeeSalaries[j] = tempSalary;

					String tempName = employeeNames[i];
					employeeNames[i] = employeeNames[j];
					employeeNames[j] = tempName;
				}

			}
		}
	}

	private static void displayTopPaidEmployees(String[] employeeNames, double[] employeeSalaries, int employeeCount) {
		int limit = Math.min(NUM_OF_TOP_EMPLOYEES_SHOWN, employeeCount);

		for (int i = 0; i < limit; i++) {
			if (employeeSalaries[i] % 1 == 0) {
				System.out.printf("#%d:%s:%.0f%n", i + 1, employeeNames[i], employeeSalaries[i]);
			} else {
				System.out.printf("#%d:%s:%s%n", i + 1, employeeNames[i], employeeSalaries[i]);
			}
		}
	}

	public static void main(String[] args){

		String[] employeeNames = new String[MAX_ARRAY_LENGTH];
		double[] employeeSalaries = new double[MAX_ARRAY_LENGTH];

		int employeeCount = readEmployees(employeeNames, employeeSalaries);

		sortEmployeesBySalary(employeeNames, employeeSalaries, employeeCount);
		displayTopPaidEmployees(employeeNames,employeeSalaries, employeeCount);
	}
}
