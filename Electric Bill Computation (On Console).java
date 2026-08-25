package practice;

import java.util.*;
import java.io.*;
public class Practice {
	public static double sum;
	public static double newSum;
	public static String category;
	public static void main(String[] args) throws IOException {
		Scanner scan = new Scanner(System.in);
		FileWriter file = new FileWriter("ElectricityBillingReport.txt");
		System.out.print("How many households? ");
		int num = scan.nextInt();
		scan.nextLine();
		
		String [] householdNames = new String [num];
		double [] consumption = new double [num];
		double [] billAmount = new double [num];
		
		for (int i = 0; i < num; i++) {
			System.out.print("\nEnter household name: ");
			householdNames[i] = scan.nextLine();
			
			System.out.print("\nEnter monthly consumption (in kWh): ");
			consumption[i] = scan.nextDouble();
			scan.nextLine();
			
			savedBillReport(category, file, consumption[i], householdNames[i]);
		}		
		file.close();
		scan.close();
	}
	
	public static String getUsageCategory(double consumption) {
		category = " ";
			if (consumption >= 500) {
				category = "High Usage";
			} else if (consumption >= 200 && consumption <= 499) {
				category = "Average Usage";
			} else if (consumption < 200) {
				category = "Low Usage";
			}
			return category;
	}	
	public static double computeBill(double consumption) {
		double computation = 0;
		sum = 0;
			if (consumption < 200) {
				computation = 8.00;
					sum = consumption * computation;
			} else if (consumption >= 200 && consumption <= 499) {
				computation = 10.00;
					sum = consumption * computation;
			} else if (consumption >= 500) {
				computation = 12.00;
					sum = consumption * computation;
			}
			return sum;
	}
	public static double applyDiscount(double bill, String category) {
		double discount = 0;
		newSum = 0;
			if (category.equals("Low Usage")) {
				discount = 0.10;
					newSum = sum * discount;
			} else {
				discount = 0;
					newSum = sum;
			}
			return newSum;
	}
	public static void savedBillReport(String category, FileWriter file, double consumption, String householdNames) throws IOException {
		String finaloriginalBill = " ";
		String discountedBill = " ";
			for(int i = 0; i < householdNames.length(); i++) {
				 finaloriginalBill = String.format("Original Bill: ₱%.2f%n" , sum);
				 discountedBill = String.format("Discounted Bill: %.2f%n" , newSum);
			}
			file.write("Household: " + householdNames + "\nConsumption: " + consumption + " kWh" + "\nCategory: " + category + "\n");
			file.write(finaloriginalBill);
			file.write(discountedBill);
	}
}
