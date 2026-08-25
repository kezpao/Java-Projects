package cafe;
import java.util.*;

public class Cafe {
	public static void main(String [] args) {
		Scanner scan = new Scanner (System.in);
		
		int hotel [][] = new int [7][5];
		int rooms = 0;
		
		System.out.println("   ---Welcome to Cafe's Hotel!---   ");
		System.out.println("Get started? Y/N");
		char option = scan.next().charAt(0);
		
		do {
		System.out.println("Choose any of the options below to get started!");
		System.out.println("1. View Rooms\n2. Check In\n3. Check Out\n4. Exit");
		System.out.print("Enter choice: ");
		int choice = scan.nextInt();
		
		switch (choice) {
		case 1:
			if (rooms == 0) {
				System.out.println("No rooms at this moment.");
			} else {
				for (int x = hotel.length - 1; x >= 0; x--) {
					System.out.print("Floor " + (x+1) + ": ");
					for (int y = hotel[x].length - 1; y >= 0; y--) {
						System.out.print("[" + hotel[x][y] + "]");
						
					}
					System.out.println(" ");
				}
			}
		break;
		
		case 2:
			System.out.println("-- Current room status --");
			for (int x = hotel.length - 1; x >= 0; x--) {
				System.out.print("Floor " + (x+1) + ": ");
				for (int y = hotel[x].length - 1; y >= 0; y--) {
					System.out.print("[" + hotel[x][y] + "]");
				}
				System.out.println(" ");
				}
					System.out.println("Reserve a room?\nEnter floor (1-7): ");
					int floor = scan.nextInt() - 1;
					System.out.println("Enter room (1-5): ");
					int room = scan.nextInt() - 1;
					
				    if (floor >= 0 && floor < 7 && room >= 0 && room < 5) {
				        if (hotel[floor][room] == 0) { 
				            hotel[floor][room] = 1;    
				            rooms++;                   
				            System.out.println("Success! Room reserved.");
				        } else {
				            System.out.println("Room is already occupied!");
				        }
				    } else {
				        System.out.println("Invalid floor or room number.");
				    }
		break;		
		case 3:
			System.out.println("Would you like to check out? Y/N");
			char option2 = scan.next().charAt(0);
			
			if (option2 == 'y' || option2 == 'Y') {
			System.out.println("Enter floor (1-7): ");
			int floor2 = scan.nextInt() - 1;
			System.out.println("Enter room (1-5): ");
			int room2 = scan.nextInt() - 1;
			
		    if (floor2 >= 0 && floor2 < 7 && room2 >= 0 && room2 < 5) {
		        if (hotel[floor2][room2] == 1) { 
		            hotel[floor2][room2] = 0;    
		            rooms++;                   
		            System.out.println("Success! Room has been checked out.");
		        } else {
		            System.out.println("Room is already empty!");
		        }
		    } else {
		        System.out.println("Invalid floor or room number.");
		    	}
			} else {
				continue;
			}
		break;
		
		case 4: 
			System.out.println("Thank you for choosing Cafe's Hotels!");
			option = 'N';
			break;
		}
		} while (option == 'Y' || option == 'y');
		scan.close();
	}
}
