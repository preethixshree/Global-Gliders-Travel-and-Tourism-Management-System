package tourism;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SignupPage {
    MainPage mainPage;

    public SignupPage(MainPage mainPage) {
        this.mainPage = mainPage;
    }

    public void build(JPanel signupPanel) {
        signupPanel.setLayout(null);
        signupPanel.setBackground(Color.WHITE);

        
        JLabel loginTab = new JLabel("Login");
        JLabel signUpTab = new JLabel("Sign Up");

        loginTab.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        loginTab.setForeground(new Color(180, 180, 180));
        loginTab.setBounds(170, 20, 80, 30);
        loginTab.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        signupPanel.add(loginTab);

        signUpTab.setFont(new Font("Segoe UI", Font.BOLD, 18));
        signUpTab.setForeground(new Color(255, 102, 0));
        signUpTab.setBounds(260, 20, 80, 30);
        signUpTab.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        signupPanel.add(signUpTab);

        loginTab.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                mainPage.showLoginPanel();
            }
        });

        
        JLabel heading = new JLabel("Create Your Account");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setBounds(170, 65, 250, 30);
        signupPanel.add(heading);

        JTextField fullName = createTextField("Full Name", 70, 120, signupPanel);
        JTextField email = createTextField("Email", 70, 170, signupPanel);

        String[] countryCodes = {"+91 (India)", "+33 (France)", "+39 (Italy)", "+81 (Japan)", "+30 (Greece)", "+64 (New Zealand)", "+1 (Canada)"};
        JComboBox<String> countryCodeBox = new JComboBox<>(countryCodes);
        countryCodeBox.setBounds(70, 220, 100, 35);
        signupPanel.add(countryCodeBox);

        JTextField phone = createTextField("Phone (Max 10 digits)", 170, 220, signupPanel);

        JPasswordField password = createPasswordField("Password", 70, 270, signupPanel);
        JPasswordField confirmPassword = createPasswordField("Confirm Password", 70, 320, signupPanel);
        phone.setBounds(200, 220, 270, 35); 

        JLabel agree = new JLabel("By joining, you agree to the Terms and Privacy Policy.");
        agree.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        agree.setBounds(130, 370, 350, 20);
        signupPanel.add(agree);

        JButton signupBtn = new JButton("Sign Up");
        signupBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        signupBtn.setBackground(new Color(255, 102, 0));
        signupBtn.setForeground(Color.WHITE);
        signupBtn.setBounds(70, 420, 380, 40);
        signupPanel.add(signupBtn);

        JLabel loginPrompt = new JLabel("Already have an account? Log in");
        loginPrompt.setBounds(70, 470, 250, 20);
        loginPrompt.setForeground(Color.BLUE.darker());
        loginPrompt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loginPrompt.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        signupPanel.add(loginPrompt);

        loginPrompt.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                mainPage.showLoginPanel();
            }
        });

        signupBtn.addActionListener(e -> {
            String name = fullName.getText().trim();
            String mail = email.getText().trim();
            String code = countryCodeBox.getSelectedItem().toString().split(" ")[0];
            String phoneNum = phone.getText().trim();
            String pass = new String(password.getPassword()).trim();
            String confirm = new String(confirmPassword.getPassword()).trim();

            if (name.isEmpty() || mail.isEmpty() || phoneNum.equals("Phone (Max 10 digits)") || pass.isEmpty() || confirm.isEmpty()) {
                JOptionPane.showMessageDialog(signupPanel, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!pass.equals(confirm)) {
                JOptionPane.showMessageDialog(signupPanel, "Passwords do not match", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!phoneNum.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(signupPanel, "Phone number must be 10 digits", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                try {
                    Conn c = new Conn();
                    String query = "INSERT INTO GGUser (full_name, email, country_code, phone_number, password) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement pst = c.prepareStatement(query);
                    pst.setString(1, name);
                    pst.setString(2, mail);
                    pst.setString(3, code);
                    pst.setString(4, phoneNum);
                    pst.setString(5, pass);

                    int res = pst.executeUpdate();
                    if (res > 0) {
                    	ImageIcon icon = new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\success.png");
                    	JOptionPane.showMessageDialog(null, "Account Created Successfully!", "Success", JOptionPane.PLAIN_MESSAGE, icon);

                        mainPage.showLoginPanel();
                    } else {
                        JOptionPane.showMessageDialog(signupPanel, "Signup failed. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(signupPanel, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private JTextField createTextField(String placeholder, int x, int y, JPanel panel) {
        JTextField text = new JTextField(placeholder);
        text.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        text.setForeground(Color.GRAY);
        text.setBounds(x, y, 380, 35);
        panel.add(text);

        text.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (text.getText().equals(placeholder)) {
                    text.setText("");
                    text.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (text.getText().trim().isEmpty()) {
                    text.setText(placeholder);
                    text.setForeground(Color.GRAY);
                }
            }
        });

        return text;
    }

    private JPasswordField createPasswordField(String placeholder, int x, int y, JPanel panel) {
        JPasswordField pass = new JPasswordField(placeholder);
        pass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        pass.setForeground(Color.GRAY);
        pass.setEchoChar((char) 0);
        pass.setBounds(x, y, 380, 35);
        panel.add(pass);

        pass.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (String.valueOf(pass.getPassword()).equals(placeholder)) {
                    pass.setText("");
                    pass.setEchoChar('•');
                    pass.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (String.valueOf(pass.getPassword()).isEmpty()) {
                    pass.setText(placeholder);
                    pass.setEchoChar((char) 0);
                    pass.setForeground(Color.GRAY);
                }
            }
        });

        return pass;
    }
}
