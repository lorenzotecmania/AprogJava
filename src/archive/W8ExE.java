// lembrar de usar range no metodo de input caso aplicavel
// lembrar de fazer os metodos mais genericos possiveis
// lembrar de usar static final ao inves de final static
// lembrar de evitar usar nomes gigantes para variaveis
import java.util.Scanner;

public class W8ExE {

    static Scanner sc = new Scanner(System.in);

    static final int MAX_NUM_INPUTS = 20;

    private static float readNonNegativeFloat(){
        float userInput;
        do userInput = sc.nextFloat(); while (userInput < 0);
        return userInput;
    }
    private static String readNonEmptyString(){
        String userInput;
        do userInput = sc.next(); while (userInput.isEmpty());
        return userInput;
    }
	private static float calcAvgSalary (float salarySum, int employeeCounter){
		return salarySum/employeeCounter;
	}

	private static String[] findBelowAvgEmployees (float avgSalary,String [] employees,float [] employeesSalary, int employeeCounter){
		int arrayIndex = 0;
		String[] belowAvgEmployees = new String[employees.length];
		for (int i = 0; i < employeeCounter; i++) {
			if (employeesSalary[i] < avgSalary){
				belowAvgEmployees[arrayIndex] = employees[i];
				arrayIndex++;
			}
		}
		return belowAvgEmployees;
	}

	private static void printAvgSalary (float avgSalary){

		System.out.printf("%.1f%n",avgSalary);
	}
	private static void printBelowAvgEmployees(String[] belowAvgEmployees){
		for (String belowAvgEmployee : belowAvgEmployees)
			if (belowAvgEmployee != null)
				System.out.println(belowAvgEmployee);
	}

    public static void main (String[] args) {

		String [] employees = new String[MAX_NUM_INPUTS];
		float [] employeesSalary = new float[MAX_NUM_INPUTS];
        boolean run = true;
        int employeeCounter = 0;
		float salarySum = 0;

        while (run && employeeCounter < 20 ) {

			String employeeName = readNonEmptyString();

            if (employeeName.equals("end") && employeeCounter > 0) run = false;
			else if (!employeeName.equals("end")) {
				float employeeSalary = readNonNegativeFloat();

				salarySum += employeeSalary;

				employees[employeeCounter] = employeeName;
				employeesSalary[employeeCounter] = employeeSalary;

				employeeCounter++;
			}
        }
		float avgSalary = calcAvgSalary(salarySum,employeeCounter);
		printAvgSalary(avgSalary);
		String[] belowAvgEmployees = findBelowAvgEmployees(avgSalary, employees, employeesSalary, employeeCounter);
		printBelowAvgEmployees(belowAvgEmployees);
    }
}
