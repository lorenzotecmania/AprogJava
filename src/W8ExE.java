// lembrar de usar range no metodo de input caso aplicavel
// lembrar de fazer os metodos mais genericos possiveis
// lembrar de usar static final ao inves de final static
// lembrar de evitar usar nomes gigantes para variaveis
import java.util.Objects;
import java.util.Scanner;

public class W8ExE {

    static Scanner sc = new Scanner(System.in);

    static final int MAX_NUM_INPUTS = 20;

    private static float readNonNegativeFloat(){
        float userInput;
        do userInput = sc.nextFloat(); while (userInput > 0);
        return userInput;
    }
    private static String readNonEmptyString(){
        String userInput;
        do userInput = sc.next(); while (!userInput.isEmpty());
        return userInput;
    }
    public static void main (String[] args) {

        boolean run = true;
        int inputCounter = 0;
        String employeeName;
        int emplo
        while (run || inputCounter < 20 ) {

            employeeName = readNonEmptyString();

            if (employeeName.equals("end") && inputCounter > 0) run = false;



            inputCounter++;
        }
    }
}
