import java.util.Scanner;

public class W9ExQ {
	static Scanner sc = new Scanner(System.in);

	static final int ENTRANCE_COL_INDEX = 0;
	static final int FLOOR_COL_INDEX = 1;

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

	private static String readValidName(){
		String input;
		while (true){
			input = sc.nextLine().trim();
			if (!input.isEmpty() && !input.matches(".*\\d.*")
			return input;
		}
	}

	private static String[][] readOwners(int E, int F){
		String[][] owners = new String[F][E];
		for (int i = 0; i < E; i++){
			for (int j = 0; j < F; j++){
				owners[j][i] = readValidName();
			}
		}
		return owners;
	}

	private static int[][] findEntrancesAndFloorsOfName(String[][] owners, String name){
		int maxOwnerCount = owners[0].length * owners.length;
		int[][] entrancesAndFloorsOfName = new int[maxOwnerCount][2];
		int ownerCounter = 0;
		for (int i = 0; i < owners[0].length; i++){
			for (int j = 0; j < owners.length; j++){
				if(owners[j][i].equalsIgnoreCase(name)){
					entrancesAndFloorsOfName[ownerCounter][ENTRANCE_COL_INDEX] = j;
					entrancesAndFloorsOfName[ownerCounter][FLOOR_COL_INDEX] = i;
					ownerCounter++;
				}
			}
		}
		return  entrancesAndFloorsOfName;
	}

	private static void printApartmentsOwnedByNameInputted(int numOfEntrances,int numOfFloors,
			int[][] entrancesAndFloorsOfName, String name){
		boolean thereIs
		while ()
	}

	public static void main(String[] args){

		int numOfEntrances = readNonNegativeInt();
		int numOfFloors = readNonNegativeInt();
		String[][] owners = readOwners(numOfEntrances,numOfFloors);
		String name = readValidName();

		int[][] entrancesAndFloorsOfName = findEntrancesAndFloorsOfName(owners,name);

		printApartmentsOwnedByNameInputted(numOfEntrances,numOfFloors,entrancesAndFloorsOfName, name);
	}
}
