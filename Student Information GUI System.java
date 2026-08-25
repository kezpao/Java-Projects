package cafe;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.io.*;
import javax.swing.table.*;
import javax.swing.event.*;

public class Cafe extends JFrame {
	JLabel nameLbl, courseLbl, sectionLbl;
	JTextField nameTxt, courseTxt, sectionTxt;
	JButton addBtn, updBtn, delBtn, clrBtn;
	JTable table;
	JScrollPane pane;
	DefaultTableModel model;
	
	public Cafe() {
		setTitle("Student Information Form :D");
		setSize(445, 405);
		setLayout(null);
		setVisible(true);
		
		nameLbl = new JLabel("Name");
		courseLbl = new JLabel("Course");
		sectionLbl = new JLabel("Section");
		
		nameTxt = new JTextField();
		courseTxt = new JTextField();
		sectionTxt = new JTextField();
		
		addBtn = new JButton("Add");
		updBtn = new JButton("Update");
		delBtn = new JButton("Delete");
		clrBtn = new JButton("Clear");
		
		String [] columns = {"Name", "Course", "Section"};
		model = new DefaultTableModel(columns, 0) {
		@Override
		public boolean isCellEditable(int row, int column) {
		return false;
				} };
			
		table = new JTable(model);
		pane = new JScrollPane(table);
		
		table.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseClicked(java.awt.event.MouseEvent evt) {
				int row = table.rowAtPoint(evt.getPoint());
				
				if (row >= 0) {
				String name = model.getValueAt(row, 0).toString();
				String course = model.getValueAt(row, 1).toString();
				String section = model.getValueAt(row, 1).toString();
				} } });
		
		addBtn.addActionListener(e-> {
			model.addRow(new Object [] {nameTxt.getText(), courseTxt.getText(), sectionTxt.getText() });
			
			try(FileWriter fw = new FileWriter("Data.txt", true)) {
				String name = nameTxt.getText().toString();
				String course = courseTxt.getText().toString();
				String section = sectionTxt.getText().toString();
				
				fw.write(name + " # " + course + " # " + section + "\n");
				fw.close();
				
			} catch (IOException x) { }
			JOptionPane.showMessageDialog(this, "Added successfully! Wahoo!");
		});
		
		updBtn.addActionListener(e-> {
			int selectedRow = table.getSelectedRow();
			
			if (selectedRow < 0) {
				JOptionPane.showMessageDialog(this, "Please choose a record first!");
			} else {
				String name = model.getValueAt(selectedRow, 0).toString();
				String course = model.getValueAt(selectedRow, 1).toString();
				String section = model.getValueAt(selectedRow, 1).toString();
				
				nameTxt.setText(name);
				courseTxt.setText(course);
				sectionTxt.setText(section);
				
			} });
		
		delBtn.addActionListener(e-> {
			int selectedRow = table.getSelectedRow();
			
			if(selectedRow < 0) {
				JOptionPane.showMessageDialog(this, "Please select a row!");
			} else {
			
			int confirm = JOptionPane.showConfirmDialog(this, "Are you certain?", "Delete Confirmation", JOptionPane.YES_NO_CANCEL_OPTION);
			
			if(confirm == JOptionPane.YES_OPTION) {
				model.removeRow(table.getSelectedRow());
			} }
			
			String name = model.getValueAt(selectedRow, 0).toString();
			String course = model.getValueAt(selectedRow, 1).toString();
			String section = model.getValueAt(selectedRow, 1).toString();
			
			try (BufferedReader bw = new BufferedReader(new FileReader("Data.txt"))) {
				String line;
				StringBuilder sb = new StringBuilder();
				
				while ((line = bw.readLine()) != null) {
					String [] data = line.split(" # ");
					if(data.length == 3) {
						if (!data[0].trim().equals(name) || !data[1].trim().equals(course) || !data[2].trim().equals(section)) {
							sb.append(line).append("\n");
						} } }
			
				try (FileWriter fw = new FileWriter("Data.txt")){
					fw.write(sb.toString());
					}
				} catch (IOException x) {
					x.printStackTrace();
					refreshTable(); } });
		
		clrBtn.addActionListener(e-> {
			nameTxt.setText(" ");
			courseTxt.setText(" ");
			sectionTxt.setText(" ");
		});
		
		add(nameLbl).setBounds(10,0,50,50);
		add(courseLbl).setBounds(150,0,50,50);
		add(sectionLbl).setBounds(290,0,50,50);
		add(nameTxt).setBounds(10,35,125,25);
		add(courseTxt).setBounds(150,35,125,25);
		add(sectionTxt).setBounds(290,35,125,25);
		add(addBtn).setBounds(15,70,90,25);
		add(updBtn).setBounds(115,70,90,25);
		add(delBtn).setBounds(215,70,90,25);
		add(clrBtn).setBounds(315,70,90,25);
		add(pane).setBounds(10,100,410,265);
	}
	
	public void refreshTable() {
		model.setRowCount(0);
		try (BufferedReader bw = new BufferedReader(new FileReader("Data.txt"))) {
			String line;
			int count = 1;
			
			while ((line = bw.readLine()) != null) {
				String [] data = line.split(" # ");
				if(data.length == 3) {
					model.addRow(new Object [] {nameTxt.getText(), courseTxt.getText(), sectionTxt.getText() });
					count++;
				}
			}
		} catch (IOException x) {
	}}
	public static void main (String [] args) {
		new Cafe();
	}
}
