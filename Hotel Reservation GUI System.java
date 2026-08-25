
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.ArrayList;
import java.awt.event.*;
import java.awt.*;

public class Cafe {
	public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame("Employee Management System");

        JLabel intro =  new JLabel(" == Welcome to Cafe's Hotel == ");
        intro.setFont(new Font("Calibri", Font.BOLD, 20));
        intro.setBounds(300, 15, 500, 20);
        
        JLabel guest = new JLabel("Guest Name");
        guest.setBounds(10, 500, 100, 20);
        
        JTextField guestInput = new JTextField();
        guestInput.setBounds(10, 520, 130, 30);
        
        JLabel room = new JLabel("Room Type");
        room.setBounds(150, 500, 100, 20);
        
        JTextField roomInput = new JTextField();
        roomInput.setBounds(150, 520, 130, 30);
        
        JLabel checkIn = new JLabel("Check-in Date");
        checkIn.setBounds(290, 500, 150, 20);
        
        JTextField checkInInput = new JTextField();
        checkInInput.setBounds(290, 520, 130, 30);
        
        JLabel checkOut = new JLabel("Check-out Date");
        checkOut.setBounds(430, 500, 150, 20);
        
        JTextField checkOutInput = new JTextField();
        checkOutInput.setBounds(430, 520, 130, 30);
        
        String [] columns = {"Guest Name", "Room Type", "Check-in Date", "Check-out Date"};
        DefaultTableModel table = new DefaultTableModel();
        table.setColumnIdentifiers(columns);
        JTable model = new JTable(table);
        
        JScrollPane scrollPane = new JScrollPane(model);
        scrollPane.setBounds(10, 10, 760, 420);
        
        JButton add = new JButton("Add");
        add.setBounds(600, 520, 100, 30);
        
        JButton update = new JButton("Update");
        update.setBounds(600, 560,100, 30);
        
        JButton delete = new JButton("Delete");
        delete.setBounds(600, 600, 100, 30);

        JButton exit = new JButton("Exit");
        exit.setBounds(600, 640, 100, 30);

        add.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent e){
        	table.addRow(new Object[] {guestInput.getText(), roomInput.getText(), checkInInput.getText(), checkOutInput.getText()});
        	JOptionPane.showMessageDialog(frame, "Reservation Added!");

                try (BufferedWriter writer = new BufferedWriter(new FileWriter("reservations.txt", true))) {
                        writer.write(guestInput.getText() + " # " + roomInput.getText() + " # "
                         + checkInInput.getText() + " # " + checkOutInput.getText());
                        writer.newLine();
                } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Error saving reservation: " + ex.getMessage());
                }
        	}});
        
        delete.addActionListener(new ActionListener () {
                @Override
                public void actionPerformed(ActionEvent e) {
                        int i = model.getSelectedRow();
                        if (i >= 0) {
                                int confirm = JOptionPane.showConfirmDialog(frame, "Are you sure you want to delete this reservation?", "Delete Confirmation", JOptionPane.YES_NO_OPTION);
                                if (confirm != JOptionPane.YES_OPTION) {
                                        return;
                                }
                                table.removeRow(i);
                                JOptionPane.showMessageDialog(frame, "Reservation Deleted!");
                        } else {
                                JOptionPane.showMessageDialog(frame, "Please select a reservation to delete.");
                        }
                }
        });

        update.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                        int i = model.getSelectedRow();
                        if (i >= 0) {
                                table.setValueAt(guestInput.getText(), i, 0);
                                table.setValueAt(roomInput.getText(), i, 1);
                                table.setValueAt(checkInInput.getText(), i, 2);
                                table.setValueAt(checkOutInput.getText(), i, 3);
                                JOptionPane.showMessageDialog(frame, "Reservation Updated!");
                        } else {
                                JOptionPane.showMessageDialog(frame, "Please select a reservation to update.");
                        }
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter("reservations.txt"))) {
                                for (int row = 0; row < table.getRowCount(); row++) {
                                        writer.write(table.getValueAt(row, 0) + " # " + table.getValueAt(row, 1) + " # "
                                         + table.getValueAt(row, 2) + " # " + table.getValueAt(row, 3));
                                        writer.newLine();
                                }
                        } catch (IOException ex) {
                                JOptionPane.showMessageDialog(frame, "Error saving reservations: " + ex.getMessage());
                        }
                }
        });

        exit.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                        System.exit(0);
                }
        });

        frame.add(update);
        frame.add(exit);
        frame.add(delete);
        frame.add(scrollPane);
        frame.add(add);
        frame.add(checkOutInput);
        frame.add(checkOut);
        frame.add(checkInInput);
        frame.add(checkIn);
        frame.add(roomInput);
        frame.add(guestInput);
        frame.add(room);
        frame.add(guest);
        frame.add(intro);
        
        frame.setSize(800, 720);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
}
	}

