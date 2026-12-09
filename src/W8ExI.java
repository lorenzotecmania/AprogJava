import java.util.Scanner;

public class W8ExI {

	static Scanner sc = new Scanner(System.in);

	static final int NUMBER_OF_FLOORS = 4;
	static final int NUMBER_OF_ENTRANCES = 3;
	static final int MAX_ARRAY_SIZE = NUMBER_OF_FLOORS * NUMBER_OF_ENTRANCES;

	private static String readValidName(){
		String input;
		while (true){
			input = sc.nextLine().trim();
			if (!input.isEmpty() && !input.matches(".*\\d.*"))
				return input;
		}
	}

	private static String[][] makeApartmentMatrix(){
		String[][] apartmentMatrix = new String[NUMBER_OF_FLOORS][NUMBER_OF_ENTRANCES];
		for (int col = 0; col < NUMBER_OF_ENTRANCES; col++){
			for (int row = 0; row < NUMBER_OF_FLOORS; row++){
				apartmentMatrix[row][col] = readValidName();
			}
		}
		return apartmentMatrix;
	}

	private static int findApartmentsOfOwner(String[][] apartmentMatrix, String ownerBeingSearched){
		int matchCounter = 0;
		for (int col = 0; col < NUMBER_OF_ENTRANCES; col++){
			for (int row = 0; row < NUMBER_OF_FLOORS; row++){
				if(apartmentMatrix[row][col].equals(ownerBeingSearched)){
					ownedFloorNumberList[matchCounter] = row;
					ownedEntranceNumberList[matchCounter] = col;
					matchCounter++;
				}
			}
		}
		return matchCounter;
	}

	private static void printOwnedApartments(int foundMatchesCount, String ownerBeingSearched){
		if (foundMatchesCount == 0) System.out.println("Do not live in the building");
		else {
			for (int i = 0; i < foundMatchesCount; i++) {
				System.out.println("name=" + ownerBeingSearched);
				System.out.println("entrance=" + ownedEntranceNumberList[i]);
				System.out.println("floor=" + ownedFloorNumberList[i]);
			}
		}
	}

	static int[] ownedFloorNumberList = new int[MAX_ARRAY_SIZE];
	static int[] ownedEntranceNumberList =	new int[MAX_ARRAY_SIZE];

	public static void main(String[] args){
		String[][] apartmentMatrix = makeApartmentMatrix();
		String ownerBeingSearched = readValidName();

		int foundMatchesCount = findApartmentsOfOwner(apartmentMatrix,ownerBeingSearched);

		printOwnedApartments(foundMatchesCount,ownerBeingSearched);

	}
}
