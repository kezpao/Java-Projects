package cafe;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.ArrayList;
import java.awt.event.*;
import java.awt.*;

public class Cafe {
    public static ArrayList<String> lines;
    public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame("Employee Management System");

        JLabel intro =  new JLabel(" == Welcome to Cafe EMS Inc. == ");
        intro.setFont(new Font("Calibri", Font.BOLD, 20));
        intro.setBounds(250, 15, 500, 20);

        JLabel employeeID = new JLabel("Employee ID");
        employeeID.setBounds(20, 45, 100, 20);

        JTextField empInput = new JTextField();
        empInput.setBounds(20, 65, 160, 25);

        JLabel fullName = new JLabel("Fullname");
        fullName.setBounds(20, 95, 100, 20);

        JTextField nameInput = new JTextField();
        nameInput.setBounds(20, 115, 160, 25);

        JLabel age = new JLabel("Age");
        age.setBounds(200, 45, 100, 20);

        JTextField ageInput = new JTextField();
        ageInput.setBounds(200, 65, 160, 25);

        JLabel dob = new JLabel("Date of Birth (MM/DD/YY) ");
        dob.setBounds(20, 145, 180, 25);

        JTextField dobInput = new JTextField();
        dobInput.setBounds(20, 165, 160, 25);

        JLabel nationality = new JLabel("Nationality");
        nationality.setBounds(200, 145, 100, 20);

        JTextField nationalityInput = new JTextField();
        nationalityInput.setBounds(200, 165, 160, 25);

        JLabel contact = new JLabel("Contact Number");
        contact.setBounds(380, 95, 120, 20);

        JTextField contactInput = new JTextField();
        contactInput.setBounds(380, 115, 160, 25);

        JLabel email = new JLabel("Email");
        email.setBounds(380, 145, 100, 20);  

        JTextField emailInput = new JTextField();
        emailInput.setBounds(380, 165, 160, 25);

        JLabel department = new JLabel("Department");
        department.setBounds(560, 95, 100, 20);

        JTextField departmentInput = new JTextField();
        departmentInput.setBounds(560, 115, 160, 25);

        JLabel position = new JLabel("Position");
        position.setBounds(560, 145, 120, 20);

        JTextField positionInput = new JTextField();
        positionInput.setBounds(560, 165, 160, 25);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(380, 45, 100, 20);

        JButton add = new JButton("Add Employee");
        add.setBounds(600, 205, 120, 30); 

        JLabel civilstatus = new JLabel("Civil Status");
        civilstatus.setBounds(200, 95, 100, 20);

        String [] options = {"Single", "Married", "Widowed", "Divorced"};
        JComboBox<String> civilStatusInput = new JComboBox<>(options);
        civilStatusInput.setBounds(200, 115, 160, 25);
        String selected = (String) civilStatusInput.getSelectedItem();

        JRadioButton rbMale = new JRadioButton("Male");
        rbMale.setBounds(380, 65, 70, 25);
        JRadioButton rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(450, 65, 80, 25);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);

        String [] columns = {"Employee ID", "Fullname", "Date of Birth", "Age", "Civil Status", "Nationality", "Gender", "Contact Number", "Email", "Department", "Position"};        
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(columns);
        JTable table = new JTable(model);
        table.setBounds(20, 250, 740, 200);

        File savedData = new File("Employee_Data.txt");
        if (savedData.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(savedData))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(" # ");
                    if (parts.length == columns.length) {
                        model.addRow(parts);
                    }
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 250, 740, 200);

        JButton clear = new JButton("New Entry");
        clear.setBounds(20, 205, 120, 30);

        JButton cleartable = new JButton("Clear Table");
        cleartable.setBounds(20, 460, 120, 30);

        JButton remove = new JButton("Remove Employee");
        remove.setBounds(430, 205, 150, 30);
        
        JButton update = new JButton("Update Record");
        update.setBounds(150, 205, 120, 30);
        
        update.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent e) {
        		int selected = table.getSelectedRow();
        		
                if (selected == -1) {
                    JOptionPane.showMessageDialog(frame, "Select a record to update!\n :D");
                    return;
                } 
                lines = new ArrayList<>();
                try (BufferedReader br = new BufferedReader(new FileReader("Employee_Data.txt"))) {
                    String line;
                    int rowCount = 0;
                    String finalgender;
                    if (rbMale.isSelected()) {
                        finalgender = "Male";
                    } else if (rbFemale.isSelected()) {
                        finalgender = "Female";
                    } else {
                        finalgender = "Invalid Gender D:";
                    }
                    while ((line = br.readLine()) != null) {
                        if (rowCount == selected) {
                            String newRecord = 
                            		empInput.getText() + " # " + 
                            nameInput.getText() + " # " + 
                            dobInput.getText() + " # " + 
                            ageInput.getText() + " # " + 
                            civilStatusInput.getSelectedItem().toString()
                             + " # " + nationalityInput.getText() + finalgender+
                            contactInput.getText() + " # " + 
                            emailInput.getText() + " # " + 
                            departmentInput.getText() + " # " + 
                            positionInput.getText() + " # " + 
                            civilStatusInput.getSelectedItem().toString();
                            
                            lines.add(newRecord);
                            
                            model.setValueAt(empInput.getText(), selected, 0);
                            model.setValueAt(nameInput.getText(), selected, 1);
                            model.setValueAt(dobInput.getText(), selected, 2);
                            model.setValueAt (ageInput.getText(), selected, 3);
                            model.setValueAt(civilStatusInput.getSelectedItem().toString(), selected, 4);
                            model.setValueAt(nationalityInput.getText(), selected, 5);
                            model.setValueAt(finalgender, selected, 6);
                            model.setValueAt(contactInput.getText(), selected, 7);
                            model.setValueAt(emailInput.getText(), selected, 8);
                            model.setValueAt(departmentInput.getText(), selected, 9);
                            model.setValueAt(positionInput.getText(), selected, 10);
                        } else {
                        	lines.add(line);
                      } rowCount++;
                        }
                    } catch (IOException ex) {
                    ex.printStackTrace();
                }
                try (BufferedWriter bw2 = new BufferedWriter(new FileWriter("Employee_Data.txt"))) {
                    for (String line : lines) {
                        bw2.write(line + "\n");
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
                JOptionPane.showMessageDialog(frame, "Record has been updated!");
             {
                return; 
            }
        	}
        });
        
        remove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                int selected = table.getSelectedRow();

                if (selected == -1) {
                    JOptionPane.showMessageDialog(frame, "Select a record to delete!\n D:");
                    return;
                } 

                int confirm = JOptionPane.showConfirmDialog(null, "Are you certain?", 
                		"Delete Confirmation", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    model.removeRow(selected);

                    lines = new ArrayList<>();
                    try (BufferedReader br = new BufferedReader(new FileReader("Employee_Data.txt"))) {
                        String line;
                        int rowCount = 0;
                        while ((line = br.readLine()) != null) {
                            if (rowCount != selected) {
                                lines.add(line);
                            }
                            rowCount++;
                        }
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }

                    try (BufferedWriter bw2 = new BufferedWriter(new FileWriter("Employee_Data.txt"))) {
                        for (String line : lines) {
                            bw2.write(line + "\n");
                        }
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                    JOptionPane.showMessageDialog(frame, "Selected employee has been removed!");
                } else {
                    return; 
                }
        }});

        cleartable.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e) {
                model.setRowCount(0);
                try (PrintWriter pw = new PrintWriter("Employee_Data.txt")) {
                } catch (FileNotFoundException ex) {
                    ex.printStackTrace();
                }
                JOptionPane.showMessageDialog(frame, "Table has been cleared!");
            }
        });

        clear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                empInput.setText("");
                nameInput.setText(""); 
                dobInput.setText("");
                ageInput.setText("");
                nationalityInput.setText("");
                contactInput.setText("");
                emailInput.setText("");
                departmentInput.setText("");
                positionInput.setText("");
            }
        });

        add.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = (String) civilStatusInput.getSelectedItem();
                String finalgender;
                if (rbMale.isSelected()) {
                    finalgender = "Male";
                } else if (rbFemale.isSelected()) {
                    finalgender = "Female";
                } else {
                    finalgender = "Invalid Gender D:";
                }
                model.addRow(new Object[]{empInput.getText(), nameInput.getText(), dobInput.getText(), ageInput.getText(), selected, nationalityInput.getText(), finalgender, contactInput.getText(), emailInput.getText(), departmentInput.getText(), positionInput.getText()});
                JOptionPane.showMessageDialog(frame, "Employee Added Successfully!");

                try {
                    FileWriter fw = new FileWriter("Employee_Data.txt", true);
                    BufferedWriter bw = new BufferedWriter(fw);
                    bw.write(empInput.getText() + " # " + nameInput.getText() + " # " + dobInput.getText() + " # " + ageInput.getText() + " # " + selected + " # " + nationalityInput.getText() + " # " + finalgender + " # " + contactInput.getText() + " # " + emailInput.getText() + " # " + departmentInput.getText() + " # " + positionInput.getText());
                    bw.newLine();
                    bw.close();
                    fw.close();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    empInput.setText(model.getValueAt(selectedRow, 0).toString());
                    nameInput.setText(model.getValueAt(selectedRow, 1).toString());
                    dobInput.setText(model.getValueAt(selectedRow, 2).toString());
                    ageInput.setText(model.getValueAt(selectedRow, 3).toString());
                    civilStatusInput.setSelectedItem(model.getValueAt(selectedRow, 4).toString());
                    nationalityInput.setText(model.getValueAt(selectedRow, 5).toString());
                    contactInput.setText(model.getValueAt(selectedRow, 7).toString());
                    emailInput.setText(model.getValueAt(selectedRow, 8).toString());
                    departmentInput.setText(model.getValueAt(selectedRow, 9).toString());
                    positionInput.setText(model.getValueAt(selectedRow, 10).toString());
                    String genderValue = model.getValueAt(selectedRow, 6).toString();
                    if (genderValue.equals("Male")) {
                        rbMale.setSelected(true);
                    } else if (genderValue.equals("Female")) {
                        rbFemale.setSelected(true);
                    } else {
                        genderGroup.clearSelection();
                    }
                }
            }});
        frame.add(update);
        frame.add(intro);
        frame.add(employeeID);
        frame.add(empInput);
        frame.add(fullName);
        frame.add(nameInput);
        frame.add(age);
        frame.add(ageInput);
        frame.add(dob);
        frame.add(dobInput);
        frame.add(nationality);
        frame.add(nationalityInput);
        frame.add(contact);
        frame.add(contactInput);
        frame.add(email);
        frame.add(emailInput);
        frame.add(department);
        frame.add(departmentInput);
        frame.add(position);
        frame.add(positionInput);
        frame.add(gender);
        frame.add(add);
        frame.add(remove);
        frame.add(scrollPane);
        frame.add(civilstatus);
        frame.add(civilStatusInput);
        frame.add(rbMale);
        frame.add(rbFemale);
        frame.add(clear);
        frame.add(cleartable);

        frame.setSize(800, 600);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        }
    } 
