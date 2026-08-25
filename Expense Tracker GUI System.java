package cafe;
import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Cafe extends JFrame {
	
	static JFrame frame;
	static JLabel label;
	static JLabel receipt;
	static JLabel store;
	static JLabel total;
	static JLabel tax;
	static JLabel finalAmount;
	static JTextField taxInput;
	static JTextField finAmInput;
	static JButton record;
	static JButton clear;
	static FileWriter file;
	static JTextField input1;
	static JTextField input2;
	static JTextField input3;
	
	public static void main(String [] args) throws IOException {
		
		FileWriter file = new FileWriter ("Data.txt");
		
		frame = new JFrame("Expense Tracker");
		label = new JLabel("Expense Tracker! :D");
		label.setBounds(110, -15 ,200,50);
		
//		label.setBounds()
		record = new JButton("Record");
		record.setBounds(50,260,100,30);
		
		clear = new JButton("Clear");
		clear.setBounds(150,260,100,30);
		
		input1 = new JTextField();
		input1.setBounds(120,20,150,25);
		
		receipt = new JLabel("Receipt Number: ");
		receipt.setBounds(20,20,100,25);
		
		input2 = new JTextField();
		input2.setBounds(120,60,150,25);
		
		store = new JLabel("Store Name: ");
		store.setBounds(20,60,100,25);
		
		input3 = new JTextField();
		input3.setBounds(120,100,150,25);
		
		total = new JLabel("Total Cost: ");
		total.setBounds(20,100,100,25);
		
		tax = new JLabel("Tax(12%): ");
		tax.setBounds(20,160,100,25);
		
		taxInput = new JTextField();
		taxInput.setBounds(120,160,150,25);
		taxInput.setEditable(false);
		
		finalAmount = new JLabel("Final Amount: ");
		finalAmount.setBounds(20,200,100,25);
		
		finAmInput = new JTextField();
		finAmInput.setBounds(120,200,150,25);
		finAmInput.setEditable(false);
		
		clear.addActionListener(e -> {
			input1.setText(" ");
			input2.setText(" ");
			input3.setText(" ");
			taxInput.setText(" ");
			finAmInput.setText(" ");
			JOptionPane.showMessageDialog(frame, "Record cleared! :D");
		});
		
		record.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) {
				try {
				double rawCost = Double.parseDouble(input3.getText());
				double totalcost = rawCost * 0.12;
				double sum = rawCost + totalcost;
				
				taxInput.setText(String.format("%.2f", sum));
				finAmInput.setText(String.format("%.2f", totalcost));
				
				FileWriter file = new FileWriter("Data.txt", true);
				BufferedWriter bw = new BufferedWriter(file);
				bw.write("Receipt " + input1.getText() + " | Store: " + input2.getText() + " | Total: " + sum); 
				
				bw.close();
				file.close();
				
				JOptionPane.showMessageDialog(frame, "Recorded successfully! Wahoo!");
				
		} catch (NumberFormatException ex)  {
			JOptionPane.showMessageDialog(frame, "Not a valid number!");
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(frame, "File didn't save D:");
		}
				}});
		
		frame.addWindowListener(new WindowAdapter () { 
			public void windowClosing(WindowEvent windowEvent) {
				System.exit(0);
			}
		});
		
		frame.add(taxInput);
		frame.add(finAmInput);
		frame.add(tax);
		frame.add(finalAmount);
		frame.add(store);
		frame.add(total);
		frame.add(receipt);
		frame.add(input1);
		frame.add(input2);
		frame.add(input3);
		frame.add(clear);
		frame.add(record);
		frame.add(label);
		frame.setSize(350,450);
		frame.setLayout(null);
		frame.setVisible(true);
	}
}


