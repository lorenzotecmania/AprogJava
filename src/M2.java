import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class M2 {

	static Scanner sc;

	// os comentários ocupam imenso espaço então apaga aqueles que deixares de necessitar porfa

	// troquei a ordem dos métodos, agr eles estão acima da main
	// e estão por ordem de uso

	// mudei os métodos para serem private, já que é o mais correto
	// sem estarmos a usar classes ( o main tem de ser public )

	// adicionei 2 métodos para ler o input e validar-lo, o nosso programa não pode crashar
	// se o utilizador for estupído


<<<<<<< HEAD
        do{ userInput = sc.nextInt();
        } while(userInput < minInput || userInput > maxInput);
=======
	private static int readIntInRange(int minInput, int maxInput){
		int userInput;
>>>>>>> d573f6f6f16925e16ce72bebd803285678f05c64

		do{ userInput = sc.nextInt();
		} while(userInput < minInput || userInput > maxInput);

		return userInput;
	}

	private static String readNonEmptyLine(){
		String userInput;

		do{ userInput = sc.nextLine(); } while(userInput.isEmpty());

<<<<<<< HEAD
    // mudei o nome deste mét_odo de "extrairElementos" para "countStringElements"
    // de forma a indiciar o tipo de valor que retorna (int)
=======
		return userInput;
	}
>>>>>>> d573f6f6f16925e16ce72bebd803285678f05c64

	// mudei o nome deste mét_odo de "extrairElementos" para "countStringElements"
	// de forma a indiciar o tipo de valor que retorna (int)

<<<<<<< HEAD
    // mudei o nome deste méto_do de "extractNames" para "extractStringElements"
    // de forma a ser mais explicito o parametro que recebe e para ser mais genérico
    // (com nomes de variaveis aproveita para ser o mais explicito possivel
    // ainda que o nome fique grande, hoje em dia esse é o standart por causa do
    // auto-complete)

    // mudei a variável local "peoplesName" para "string" para proceder com
    // o processo de tornar mais generico o méto_do.
=======
	private static int countStringElements(String frase) {
		// Contar quantas vírgulas existem para saber a dimensão do array (nº de elementos = nº de vírgulas + 1)
		int numOfElements = 1;
		for (int i = 0; i < frase.length(); i++) {
			if (frase.charAt(i) == ',') {
				numOfElements++;
			}
		}
		return numOfElements;
	}

	// mudei o nome deste méto_do de "extractNames" para "extractStringElements"
	// de forma a ser mais explicito o parametro que recebe e para ser mais genérico
	// (com nomes de variaveis aproveita para ser o mais explicito possivel
	// ainda que o nome fique grande, hoje em dia esse é o standart por causa do
	// auto-complete)
>>>>>>> d573f6f6f16925e16ce72bebd803285678f05c64

	// mudei a variável local "peoplesName" para "string" para proceder com
	// o processo de tornar mais generico o méto_do.

	// mudei a variável local "people" para "NumOfElements" pelo mesmo motivo

	//mudei a variável local "names" para "elementsArray"

	private static String[] extractStringElements(String string, int NumOfElements) {
		String[] elementsArray = new String[NumOfElements];

		for (int index = 0; index < NumOfElements - 1; index++) {
			int position = string.indexOf(",");
			elementsArray[index] = string.substring(0, position).trim();
			string = string.substring(position + 1);
		}
		elementsArray[NumOfElements - 1] = string.trim();

<<<<<<< HEAD
    // este mét_odo era chamado "saveData" que não é explícito para
    // "readMatrixData" sendo a matriz um array 2D
=======
		return elementsArray;
	}
>>>>>>> d573f6f6f16925e16ce72bebd803285678f05c64

	// este mét_odo era chamado "saveData" que não é explícito para
	// "readMatrixData" sendo a matriz um array 2D

	// mudei o pârametro/variável local "socialMedia" para "matrixDimensions"

	// mudei o nome das variáveis de iteração de "people" e "app" para "collumn"
	// e "row" respetivamente

<<<<<<< HEAD
    // mudei o mét_odo para ser do tipo int[][] ao invés de void
=======
	//removi o parâmetro "Scanner sc" pois vamos optar por declarar um scanner global
>>>>>>> d573f6f6f16925e16ce72bebd803285678f05c64

	// mudei o mét_odo para ser do tipo int[][] ao invés de void

<<<<<<< HEAD
    private static int[][] readMatrixData(int numOfRows, int numOfColumns) {
        int[][] matrixData = new int[numOfRows][numOfColumns];

        for (int row = 0; row < numOfRows; row++) {
            for (int column = 0; column < numOfColumns; column++) {
                matrixData[row][column] = readIntInRange(0, Integer.MAX_VALUE);
            }
        }
        return matrixData;
    }
    // mudei várias coisas no main de tal forma que os métodos funcionassem
    // de acordo com o seu propósito.
=======
	// não percebo o porquê de teres posto um parametro para entrarem as dimensões
	// da matriz em que ele proprio é uma matriz então mandei isso fora e simplifiquei:
	// dois parametros: numOfCollumns, numOfRows

	private static int[] findMostActiveUsers(int[][] timeMatrix, String socialMediaName){

	}
>>>>>>> d573f6f6f16925e16ce72bebd803285678f05c64

	private static int[][] readMatrixData(int numOfCollumns, int numOfRows){

<<<<<<< HEAD
    private static void printUsageTable(String[] personList,String[] socialMediaList,int[][] timeMatrix){
        System.out.printf("b) Social Media Usage (minutes/day)%n");
        System.out.printf("%-10s","");
        for (String s : socialMediaList) {
            System.out.printf("%10s", s);
        }
        System.out.printf("%n");
        for (int person = 0; person < personList.length; person++){
            System.out.printf("%-10s", personList[person]);
            for (int social = 0; social < socialMediaList.length; social++){
                System.out.printf("%10d", timeMatrix[person][social]);
            }
            System.out.printf("%n");
        }
    }
// alínea c)

    // se repares bem no output de exemplo vais ver que o espaço até ao ":" é bem maior que o maior nome
    // O gap que existe aí é o mesmo que as outra alineas até à g) : 10 caratéres
    // logo comentei o mét_odo que cacula o comprimento do maior nome pois não é necessário aqui
    // se for necessário noutras alineas voltas a ativar o méto_do
    private static void printDailyUsage(String[] person, int[][] timeSpentMatrix) {
        for (int whoIsIt = 0; whoIsIt < person.length; whoIsIt++) {
            int sum = 0;
            for (int app = 0; app < timeSpentMatrix[whoIsIt].length; app++) {
                sum += timeSpentMatrix[whoIsIt][app];
            }
            double average = (double) sum / timeSpentMatrix[whoIsIt].length;
            System.out.printf("%-10s : %3d min (%5.1f min average/network)%n", person[whoIsIt], sum, average);
        }
    }
    //    public static int calculateMaxLength(String[]persons){
//        int maxNameLength = 0;
//        for (String personName : persons) {
//            if (personName.length() > maxNameLength) {
//                maxNameLength = personName.length();
//            }
//        }
//        return maxNameLength;
//    }
    public static void main(String[] args) throws FileNotFoundException{
        sc = new Scanner(System.in);

        System.out.printf(
                "Escolha o seu método de input: %n1 - Ficheiro de texto%n2 - Input do teclado%n");

        int choice = readIntInRange (1,2);

        if (choice == 1) sc = new Scanner(new File("input.txt"));
        else sc = new Scanner (System.in);

        String peoplesNames = readNonEmptyLine();
        int numOfPeople = countStringElements(peoplesNames);
        String[] personList = extractStringElements(peoplesNames, numOfPeople);
=======
		int[][] matrixData = new int[numOfCollumns][numOfRows];
>>>>>>> d573f6f6f16925e16ce72bebd803285678f05c64

		for (int collumn = 0; collumn < numOfCollumns; collumn++) {
			for (int row = 0; row < numOfRows; row++) {
				matrixData[collumn][row] = readIntInRange(0,Integer.MAX_VALUE);
			}
		}
		return matrixData;
	}
	// mudei várias coisas no main de tal forma que os métodos funcionassem
	// de acordo com o seu propósito.

<<<<<<< HEAD
        int[][] timeSpentMatrix = readMatrixData(numOfPeople,numSocialMedia);
//b)
        printUsageTable(personList,socialMediaList,timeSpentMatrix);
//c)
        System.out.printf("%nc) Daily Usage%n");
        printDailyUsage(personList, timeSpentMatrix);

        sc.close();
    }
=======
	// mudei o array string "person" para "personList" e "socialMedia" para "socialMediaList"

	private static void printUsageTable(String[] personList,String[] socialMediaList,int[][] timeMatrix){
		System.out.printf(   "b) Social Media Usage (minutes/day)%n");
		System.out.printf("   %-10s","");
		for (String s : socialMediaList) {
			System.out.printf("%10s", s);
		}
		System.out.printf("%n");
		for (int person = 0; person < personList.length; person++){
			System.out.printf("   %-10s", personList[person]);
			for (int social = 0; social < socialMediaList.length; social++){
				System.out.printf("%10d", timeMatrix[social][person]);
			}
			System.out.printf("%n");
		}
	}

	private static void printMostActiveUsers(int[] socialMediaNames, int[][] mostActiveUsers){
		for (int i = 0; i < socialMediaNames.length; i++){
			System.out.printf("%10s:",socialMediaNames[i]);
			for (int i = 0; i <
		}
	}

	public static void main(String[] args) throws FileNotFoundException{
		sc = new Scanner(System.in);

		System.out.printf(
				"Escolha o seu método de input: %n1 - Ficheiro de texto%n2 - Input do teclado%n");

		int choice = readIntInRange (1,2);

		if (choice == 1) sc = new Scanner(new File("input.txt"));
		else sc = new Scanner (System.in);

		String peoplesNames = readNonEmptyLine();
		int numOfPeople = countStringElements(peoplesNames);
		String[] personList = extractStringElements(peoplesNames, numOfPeople);

		String socialMediaName = readNonEmptyLine();
		int numSocialMedia = countStringElements(socialMediaName);
		String[] socialMediaList = extractStringElements(socialMediaName, numSocialMedia);

		int[][] timeMatrix = readMatrixData(numSocialMedia,numOfPeople);

		printUsageTable(personList,socialMediaList,timeMatrix);


		sc.close();
	}


>>>>>>> d573f6f6f16925e16ce72bebd803285678f05c64
}