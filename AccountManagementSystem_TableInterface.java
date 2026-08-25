import java.awt.*;
import java.io.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AccountManagementSystem_TableInterface extends JFrame {
    static JButton addBtn, loadBtn, updateBtn, deleteBtn, exitBtn, backBtn;
    static DefaultTableModel model;
    static JTable table;
    static JLabel title, cat, flower;
    static ImageIcon catIcon, flowerIcon;
    
    public AccountManagementSystem_TableInterface() {
        setTitle("Account Management");
        setSize(1070, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null); 
        getContentPane().setBackground(new Color(255, 255, 240));
        setLayout(null);
        
        catIcon = new ImageIcon("D:/ouo/Java/Account Management System/images/cat.jpg");
        if (catIcon.getImageLoadStatus() == MediaTracker.COMPLETE) {
            Image scaledImage = catIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            catIcon = new ImageIcon(scaledImage);
        }
        setIconImage(catIcon.getImage());

        flowerIcon = new ImageIcon("D:/ouo/Java/Account Management System/images/flower.jpg");
        if (flowerIcon.getImageLoadStatus() == MediaTracker.COMPLETE) {
            Image scaledImage = flowerIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            flowerIcon = new ImageIcon(scaledImage);
        }

        flower = new JLabel(flowerIcon);
        add(flower).setBounds(930, 250, 90, 90);

        cat = new JLabel(catIcon);
        add(cat).setBounds(930, 340, 100, 100);

        String [] columns = {"No.", "Username", "Password", "Full Name"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        title = new JLabel("Account Management System");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title).setBounds(390, 10, 300, 30);

        addBtn = new JButton("Add");
        addBtn.setBackground(new Color(52, 120, 246));
        addBtn.setForeground(Color.WHITE);
        addBtn.setBorderPainted(false);

        loadBtn = new JButton("Load");
        loadBtn.setBackground(new Color(46, 204, 113));
        loadBtn.setForeground(Color.WHITE);
        loadBtn.setBorderPainted(false);
        
        updateBtn = new JButton("Update");
        updateBtn.setBackground(new Color(255, 206, 27));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setBorderPainted(false);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBackground(new Color(231, 76, 60));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setBorderPainted(false);

        exitBtn = new JButton("Exit");
        exitBtn.setBackground(new Color(105, 105, 105));
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setBorderPainted(false);

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.rowAtPoint(evt.getPoint());
                if (row >= 0) {
                    String username = model.getValueAt(row, 1).toString();
                    String password = model.getValueAt(row, 2).toString();
                    String fullname = model.getValueAt(row, 3).toString();
                }
            }
        });

        addBtn.addActionListener(e -> {
            new AccountManagementSystem_Register();
            dispose();
        });

        loadBtn.addActionListener(e -> {
            String confirm = JOptionPane.showInputDialog(this, "Enter username or full name to search (leave empty to load all):", "Search Records", JOptionPane.QUESTION_MESSAGE);
            if (confirm == null) {
                return;
            }
            if (confirm.trim().isEmpty()) {
                refreshTable();
            } else {
                searchTable(confirm.trim());
            }
        });

         updateBtn.addActionListener(e -> {
                updateRecord();
         });

         deleteBtn.addActionListener(e ->{
            int selectedRow = table.getSelectedRow();
            if (selectedRow < 0) {
                JOptionPane.showMessageDialog(this, "Please select a row first.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String username = model.getValueAt(selectedRow, 1).toString();
                String password = model.getValueAt(selectedRow, 2).toString();
                String fullname = model.getValueAt(selectedRow, 3).toString();
            
                model.removeRow(selectedRow);
        
                try (BufferedReader br = new BufferedReader(new FileReader("Recorded Users.txt"))) {
                    String line;
                    StringBuilder sb = new StringBuilder();
                    while ((line = br.readLine()) != null) {
                        String[] data = line.split(" , ");
                        if (data.length == 3) {
                            if (!data[0].trim().equals(username) || !data[1].trim().equals(password) || !data[2].trim().equals(fullname)) {
                                sb.append(line).append("\n");
                            }
                        }
                    }
                    
                    try (FileWriter fw = new FileWriter("Recorded Users.txt")) {
                        fw.write(sb.toString());
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
                 refreshTable();
            }
         });

         exitBtn.addActionListener(e -> System.exit(0));

         try (BufferedReader br = new BufferedReader(new FileReader("Recorded Users.txt"))) {
            String line;
            int count = 1;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(" , ");
                if (data.length == 3) {
                    model.addRow(new Object[]{count, data[0], data[1], data[2]});
                    count++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        add(exitBtn).setBounds(930, 210, 100, 30);
        add(updateBtn).setBounds(930, 170, 100, 30);
        add(deleteBtn).setBounds(930, 130, 100, 30);
        add(loadBtn).setBounds(930, 90, 100, 30);
        add(addBtn).setBounds(930, 50, 100, 30);
        add(scroll).setBounds(10, 50, 900, 350);

        setVisible(true);
    }

    public void updateRecord() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a row first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to update this record?", "Confirm Update", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String username = model.getValueAt(selectedRow, 1).toString();
        String password = model.getValueAt(selectedRow, 2).toString();
        String fullname = model.getValueAt(selectedRow, 3).toString();

        JFrame updateFrame = new JFrame("Update Record");
        updateFrame.setSize(320, 240);
        updateFrame.setLocationRelativeTo(this);
        updateFrame.setLayout(null);
        updateFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField newUN = new JTextField(username);
        JTextField newPass = new JTextField(password);
        JTextField newName = new JTextField(fullname);

        JButton save = new JButton("Save");
        save.setBackground(new Color(46, 204, 113));
        save.setForeground(Color.WHITE);

        JButton cancel = new JButton("Cancel");
        cancel.setBackground(new Color(231, 76, 60));
        cancel.setForeground(Color.WHITE);

        newUN.setBounds(20, 20, 280, 30);
        newPass.setBounds(20, 60, 280, 30);
        newName.setBounds(20, 100, 280, 30);
        save.setBounds(40, 150, 100, 30);
        cancel.setBounds(180, 150, 100, 30);

        updateFrame.add(newUN);
        updateFrame.add(newPass);
        updateFrame.add(newName);
        updateFrame.add(save);
        updateFrame.add(cancel);

        save.addActionListener(e -> {
            String newUsername = newUN.getText();
            String newPassword = newPass.getText();
            String newFullname = newName.getText();

            model.setValueAt(newUsername, selectedRow, 1);
            model.setValueAt(newPassword, selectedRow, 2);
            model.setValueAt(newFullname, selectedRow, 3);

            try (BufferedReader br = new BufferedReader(new FileReader("Recorded Users.txt"))) {
                String line;
                StringBuilder sb = new StringBuilder();
                while ((line = br.readLine()) != null) {
                    String[] data = line.split(" , ");
                    if (data.length == 3) {
                        if (data[0].trim().equals(username) && data[1].trim().equals(password) && data[2].trim().equals(fullname)) {
                            sb.append(newUsername).append(" , ").append(newPassword).append(" , ").append(newFullname).append("\n");
                        } else {
                            sb.append(line).append("\n");
                        }
                    }
                }

                try (FileWriter fw = new FileWriter("Recorded Users.txt")) {
                    fw.write(sb.toString());
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            updateFrame.dispose();
        });

        cancel.addActionListener(e -> updateFrame.dispose());

        updateFrame.setVisible(true);
    }
    
    public static void refreshTable() {
        model.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader("Recorded Users.txt"))) {
            String line;
            int count = 1;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(" , ");
                if (data.length == 3) {
                    model.addRow(new Object[]{count, data[0], data[1], data[2]});
                    count++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void searchTable(String query) {
        model.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader("Recorded Users.txt"))) {
            String line;
            int count = 1;
            String lowerQuery = query.toLowerCase();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(" , ");
                if (data.length == 3) {
                    String username = data[0].trim();
                    String fullname = data[2].trim();
                    if (username.toLowerCase().contains(lowerQuery) || fullname.toLowerCase().contains(lowerQuery)) {
                        model.addRow(new Object[]{count, username, data[1].trim(), fullname});
                        count++;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
