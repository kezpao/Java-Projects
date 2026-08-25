package groupProject;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Store_Sales_Analyzer {
		public static Scanner scan;
		public static FileWriter file;
		public static double [] sales;
		public static String data;		
		
	public static void main (String [] args) throws IOException {
		scan = new Scanner (System.in);
		file = new FileWriter("Sales_Report.txt" , true);
		inputSales();
		evaluatePerformance(sales);
		file.write("Sales Report: \n");
		SaveReport();
		file.close();
		scan.close();
	} public static double[] inputSales() {
		System.out.print("How many branches to analyze? ");
		int num = scan.nextInt();
		sales = new double [num];	
		System.out.println("\nEnter weekly sales for 4 branches: ");
		for (int i = 0; i < num; i++) {
			System.out.print("Branch " + (i+1) + ": ");
			sales[i] = scan.nextDouble();
		} return sales;
	} public static String evaluatePerformance(double [] sales) {
		String category = " ";
		for(int i = 0; i < sales.length; i++) {
			double finalreport = sales[i];
			if (finalreport < 50000) {
				category = " - Needs Improvement";
			}	 else if (finalreport > 100000) {
				category = " - Excellent Performance";
			}	 else {
				category = " - Good Performance";	
			}
		} return category;
	} public static void SaveReport() throws IOException {
		for(int i = 0; i < sales.length; i++) {
			String category;
			double finalreport = sales[i];
			if (finalreport < 50000) {
				category = " - Needs Improvement";
			}	 else if (finalreport > 100000) {
				category = " - Excellent Performance";
			}	 else {
				category = " - Good Performance";	
			}
			String data = String.format("Branch %d: ₱%.2f%s%n" , i+1, finalreport , category);
			file.write(data);
		}
	}
}