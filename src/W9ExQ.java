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
			if (!input.isEmpty() && !input.matches(".*\\d.*")) {
				return input;
			}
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
		int[][] tempEntrancesAndFloorsOfName = new int[maxOwnerCount][2];
		int ownerCounter = 0;
		for (int i = 0; i < owners[0].length; i++){
			for (int j = 0; j < owners.length; j++){
				if(owners[j][i].equalsIgnoreCase(name)){
					tempEntrancesAndFloorsOfName[ownerCounter][ENTRANCE_COL_INDEX] = i;
					tempEntrancesAndFloorsOfName[ownerCounter][FLOOR_COL_INDEX] = j;
					ownerCounter++;
				}
			}
		}
		int[][] entrancesAndFloorsOfName = new int[ownerCounter][2];
		for (int i = 0; i < ownerCounter; i++){
			entrancesAndFloorsOfName[i][ENTRANCE_COL_INDEX] = tempEntrancesAndFloorsOfName[i][ENTRANCE_COL_INDEX];
			entrancesAndFloorsOfName[i][FLOOR_COL_INDEX] = tempEntrancesAndFloorsOfName[i][FLOOR_COL_INDEX];
		}

		return  entrancesAndFloorsOfName;
	}

	private static void printApartmentsOwnedByNameInputted(int numOfEntrances,int numOfFloors,
			int[][] entrancesAndFloorsOfName, String name){
		for(int i = 0; i < entrancesAndFloorsOfName.length; i++){
			System.out.println("name="+name);
			System.out.println("entrance="+entrancesAndFloorsOfName[i][ENTRANCE_COL_INDEX]);
			System.out.println("floor="+entrancesAndFloorsOfName[i][FLOOR_COL_INDEX]);
		}
		if (entrancesAndFloorsOfName.length == 0){ System.out.println("Do not live in the building"); }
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
