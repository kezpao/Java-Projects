package packageNumOne;

import java.util.Scanner;
public class assignment {
	public static void main(String [] args) {
		Scanner s = new Scanner (System.in);
		
		int stock = 0;
		int instock = 0;
		int outstock = 0;
		
		System.out.print("Enter number of products: ");
		int product = s.nextInt();
		s.nextLine(); //
	
		String[] products = new String[product];
		int[] quantities = new int[product];
		
		for (int i = 0; i < product; i++) {
			System.out.print("\nEnter name of product " + (i + 1) + ": ");
			products[i] = s.nextLine();
			
			System.out.print("Enter quantity of " + products[i] + ": ");
			quantities[i] = s.nextInt();
			s.nextLine();
			
			stock += quantities[i];
			
		if (quantities[i] >= 1) {
			instock++;
		} else {
			outstock++;
			}
		}
		System.out.println();
		
		System.out.println("Products and Quantities: " );
		for (int i = 0; i < product; i++) {
			System.out.println(products[i] + " - " + quantities[i]);
		}
		
		System.out.println();
		System.out.println("Total Quantity: " + stock);
		System.out.println("In Stock: " + instock);
		System.out.println("Out of Stock: " + outstock);
		
		s.close();
		}
	}
