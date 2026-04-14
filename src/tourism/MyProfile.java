package tourism;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.*;

public class MyProfile extends JFrame {

    private JTextField tfNumber, tfName, tfGender, tfPhone, tfEmail;
    private JTextArea tfAddress;
    private JComboBox<String> countryCombo, idProofCombo, dayCombo, monthCombo, yearCombo;
    private JButton addBtn, editBtn, saveBtn;
    private boolean detailsExist = false;
    private int uid;

    public MyProfile() {
        setTitle("My Profile");
        setBounds(300, 100, 800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        JTabbedPane tabbedPane = new JTabbedPane();
        JPanel updatePanel = new JPanel(null);

        String fullName = "", phoneNumber = "", email = "";

        try {
            Conn c = new Conn();
            String query = "SELECT uid FROM UserLoginHistory WHERE logout_time IS NULL ORDER BY login_time DESC LIMIT 1";
            PreparedStatement pst = c.prepareStatement(query);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                uid = rs.getInt("uid");
            } else {
                JOptionPane.showMessageDialog(null, "No active session found. Please log in.");
            }
            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }

        Conn connObj = new Conn();
        Connection conn = connObj.getConnection();

        try {
            String query = "SELECT full_name, phone_number, email FROM GGUser WHERE uid = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setInt(1, uid);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                fullName = rs.getString("full_name");
                phoneNumber = rs.getString("phone_number");
                email = rs.getString("email");
            }
            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        setupUIComponents(updatePanel, fullName, phoneNumber, email);

        tabbedPane.add("Add/Edit/View Personal Details", updatePanel);
        add(tabbedPane);
        setVisible(true);

        loadUserProfileDetailsFromDB(conn, uid);

        String userEmail = email;

        addBtn.addActionListener(e -> handleAddButtonClick(conn, userEmail));
        editBtn.addActionListener(e -> handleEditButtonClick());
        saveBtn.addActionListener(e -> handleSaveButtonClick(conn));
    }

    private void setupUIComponents(JPanel panel, String fullName, String phone, String email) {
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(50, 30, 100, 25);
        panel.add(lblUsername);

        JTextField tfUsername = new JTextField(fullName);
        tfUsername.setBounds(160, 30, 200, 25);
        tfUsername.setEditable(false);
        panel.add(tfUsername);

        JLabel lblId = new JLabel("ID Proof");
        lblId.setBounds(50, 70, 100, 25);
        panel.add(lblId);

        idProofCombo = new JComboBox<>();
        idProofCombo.setBounds(160, 70, 200, 25);
        idProofCombo.setEnabled(false);
        panel.add(idProofCombo);

        JLabel lblNumber = new JLabel("ID Number");
        lblNumber.setBounds(50, 110, 100, 25);
        panel.add(lblNumber);

        tfNumber = new JTextField();
        tfNumber.setBounds(160, 110, 200, 25);
        tfNumber.setEditable(false);
        panel.add(tfNumber);

        setupTextField(panel, "Name", 50, 150, tfName = new JTextField(fullName), false);
        setupTextField(panel, "Gender", 50, 190, tfGender = new JTextField(), false);
        setupDOBComboBoxes(panel);

        JLabel lblCountry = new JLabel("Country");
        lblCountry.setBounds(50, 270, 100, 25);
        panel.add(lblCountry);

        countryCombo = new JComboBox<>(new String[]{"India"});
        countryCombo.setBounds(160, 270, 200, 25);
        countryCombo.setEnabled(false);
        idProofCombo.addItem("Aadhaar");
        idProofCombo.addItem("Passport");
        idProofCombo.setSelectedItem("Aadhaar");
        panel.add(countryCombo);

        setupTextArea(panel, "Address", 50, 310);
        setupTextField(panel, "Phone", 50, 390, tfPhone = new JTextField(phone), false);
        setupTextField(panel, "Email", 50, 430, tfEmail = new JTextField(email), false);

        addBtn = new JButton("Add Details");
        addBtn.setBounds(160, 470, 150, 30);
        panel.add(addBtn);

        editBtn = new JButton("Edit");
        editBtn.setBounds(320, 470, 100, 30);
        panel.add(editBtn);

        saveBtn = new JButton("Save");
        saveBtn.setBounds(430, 470, 100, 30);
        saveBtn.setEnabled(false);
        panel.add(saveBtn);

        JLabel imageLabel = new JLabel("Click to add profile image", SwingConstants.CENTER);
        imageLabel.setBounds(500, 30, 200, 200);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        imageLabel.setOpaque(true);
        imageLabel.setBackground(Color.LIGHT_GRAY);
        imageLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.add(imageLabel);

        imageLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Choose Profile Image");
                fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

                int result = fileChooser.showOpenDialog(panel);
                if (result == JFileChooser.APPROVE_OPTION) {
                    java.io.File selectedFile = fileChooser.getSelectedFile();
                    ImageIcon selectedIcon = new ImageIcon(selectedFile.getAbsolutePath());
                    imageLabel.setBounds(500, 30, 200, 200);
                    Image img = selectedIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                    imageLabel.setIcon(new ImageIcon(img));
                    
                    imageLabel.setText(""); 
                }
            }
        });

    }

    private void setupTextField(JPanel panel, String label, int x, int y, JTextField field, boolean editable) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(x, y, 100, 25);
        panel.add(lbl);
        field.setBounds(x + 110, y, 200, 25);
        field.setEditable(editable);
        panel.add(field);
    }

    private void setupTextArea(JPanel panel, String label, int x, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(x, y, 100, 25);
        panel.add(lbl);
        tfAddress = new JTextArea();
        tfAddress.setEditable(false);
        tfAddress.setLineWrap(true);
        tfAddress.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(tfAddress);
        scrollPane.setBounds(160, y, 200, 75);
        panel.add(scrollPane);
    }

    private void setupDOBComboBoxes(JPanel panel) {
        JLabel lblDob = new JLabel("DOB");
        lblDob.setBounds(50, 230, 100, 25);
        panel.add(lblDob);

        String[] days = new String[31];
        for (int i = 0; i < 31; i++) days[i] = String.valueOf(i + 1);
        dayCombo = new JComboBox<>(days);
        dayCombo.setBounds(160, 230, 60, 25);
        dayCombo.setEnabled(false);
        panel.add(dayCombo);

        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        monthCombo = new JComboBox<>(months);
        monthCombo.setBounds(230, 230, 70, 25);
        monthCombo.setEnabled(false);
        panel.add(monthCombo);

        String[] years = new String[100];
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = 0; i < 100; i++) years[i] = String.valueOf(currentYear - i);
        yearCombo = new JComboBox<>(years);
        yearCombo.setBounds(310, 230, 80, 25);
        yearCombo.setEnabled(false);
        panel.add(yearCombo);
    }

    private void handleAddButtonClick(Connection conn, String userEmail) {
        if (!detailsExist) {
            setRemainingFieldsEditable(true);
            addBtn.setText("Save");
            addBtn.addActionListener(e2 -> {
                saveProfileDetailsToDB(conn);
                setRemainingFieldsEditable(false);
                addBtn.setEnabled(false);
                detailsExist = true;
            });
        }
    }

    private void handleEditButtonClick() {
        setEditable(true);
        saveBtn.setEnabled(true);
        editBtn.setEnabled(false);
    }

    private void handleSaveButtonClick(Connection conn) {
        updateProfileDetailsInDB(conn);
        setEditable(false);
        saveBtn.setEnabled(false);
        editBtn.setEnabled(true);
    }

    private void setEditable(boolean editable) {
        idProofCombo.setEnabled(editable);
        tfNumber.setEditable(editable);
        tfName.setEditable(editable);
        tfGender.setEditable(editable);
        dayCombo.setEnabled(editable);
        monthCombo.setEnabled(editable);
        yearCombo.setEnabled(editable);
        countryCombo.setEnabled(editable);
        tfAddress.setEditable(editable);
        tfPhone.setEditable(editable);
    }

    private void setRemainingFieldsEditable(boolean editable) {
        setEditable(editable);
        tfEmail.setEditable(false);
    }

    private void updateIdProofOptions() {
        String selectedCountry = (String) countryCombo.getSelectedItem();
        idProofCombo.removeAllItems();
        if ("India".equals(selectedCountry)) {
            idProofCombo.addItem("Aadhaar");
            idProofCombo.addItem("Passport");
            idProofCombo.setSelectedItem("Aadhaar");
        } else {
            idProofCombo.addItem("Passport");
        }
    }

    private void loadUserProfileDetailsFromDB(Connection conn, int uid) {
        try {
            String query = "SELECT * FROM UserProfileDetails WHERE uid = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setInt(1, uid);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                idProofCombo.addItem(rs.getString("id_proof_type"));
                tfNumber.setText(rs.getString("id_number"));
                tfName.setText(rs.getString("name"));
                tfGender.setText(rs.getString("gender"));
                tfAddress.setText(rs.getString("address"));
                tfPhone.setText(rs.getString("phone"));
                countryCombo.setSelectedItem(rs.getString("country"));

                java.sql.Date dob = rs.getDate("dob");
                Calendar cal = Calendar.getInstance();
                cal.setTime(dob);
                dayCombo.setSelectedItem(String.valueOf(cal.get(Calendar.DAY_OF_MONTH)));
                monthCombo.setSelectedIndex(cal.get(Calendar.MONTH));
                yearCombo.setSelectedItem(String.valueOf(cal.get(Calendar.YEAR)));

                detailsExist = true;
                addBtn.setEnabled(false);
            }
            rs.close();
            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void saveProfileDetailsToDB(Connection conn) {
        try {
            String query = "INSERT INTO UserProfileDetails (uid,id_proof_type, id_number, name, gender, dob, country, address, phone, email) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(query);

            pst.setInt(1, uid); 
            pst.setString(2, (String) idProofCombo.getSelectedItem());  
            pst.setString(3, tfNumber.getText()); 
            pst.setString(4, tfName.getText());    
            pst.setString(5, tfGender.getText());  

            String day = (String) dayCombo.getSelectedItem();
            String month = String.valueOf(monthCombo.getSelectedIndex() + 1); 
            String year = (String) yearCombo.getSelectedItem();
            String dobString = year + "-" + (month.length() == 1 ? "0" + month : month) + "-" + (day.length() == 1 ? "0" + day : day);
            java.sql.Date dob = java.sql.Date.valueOf(dobString);
            pst.setDate(6, dob); 

            pst.setString(7, (String) countryCombo.getSelectedItem());  
            pst.setString(8, tfAddress.getText());  
            pst.setString(9, tfPhone.getText());    
            pst.setString(10, tfEmail.getText());    

            int affectedRows = pst.executeUpdate();

            if (affectedRows > 0) {
                JOptionPane.showMessageDialog(null, "Profile details saved successfully.");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to save profile details.");
            }

            pst.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error saving profile details: " + e.getMessage());
        }
    }



    private void updateProfileDetailsInDB(Connection conn) {
        try {
            String query = "UPDATE UserProfileDetails SET id_proof_type=?, id_number=?, name=?, gender=?, dob=?, country=?, address=?, phone=? WHERE uid=?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, (String) idProofCombo.getSelectedItem());
            pst.setString(2, tfNumber.getText());
            pst.setString(3, tfName.getText());
            pst.setString(4, tfGender.getText());
            pst.setDate(5, getSelectedDOB());
            pst.setString(6, (String) countryCombo.getSelectedItem());
            pst.setString(7, tfAddress.getText());
            pst.setString(8, tfPhone.getText());
            pst.setInt(9, uid);
            pst.executeUpdate();
            pst.close();
            JOptionPane.showMessageDialog(null, "Profile updated successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private java.sql.Date getSelectedDOB() {
        int day = Integer.parseInt((String) dayCombo.getSelectedItem());
        int month = monthCombo.getSelectedIndex();
        int year = Integer.parseInt((String) yearCombo.getSelectedItem());
        Calendar cal = Calendar.getInstance();
        cal.set(year, month, day);
        return new java.sql.Date(cal.getTimeInMillis());
    }
    
    public static void main(String[] args) {
        new MyProfile().setVisible(true);
    }

}

