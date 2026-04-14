package tourism;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.UUID;

public class LoginPage {
    MainPage mainPage;

    public LoginPage(MainPage mainPage) {
        this.mainPage = mainPage;
    }

    public void build(JPanel loginPanel) {
        loginPanel.setLayout(null);
        loginPanel.setBackground(Color.WHITE);

        JLabel loginTab = new JLabel("Login");
        loginTab.setFont(new Font("Segoe UI", Font.BOLD, 18));
        loginTab.setForeground(new Color(255, 102, 0));
        loginTab.setBounds(170, 20, 80, 30);
        loginPanel.add(loginTab);

        JLabel signUpTab = new JLabel("Sign Up");
        signUpTab.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        signUpTab.setForeground(new Color(180, 180, 180));
        signUpTab.setBounds(260, 20, 80, 30);
        loginPanel.add(signUpTab);

        signUpTab.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        signUpTab.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                mainPage.showSignupPanel();
            }
        });

        JLabel heading = new JLabel("Log into Your Account");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setBounds(170, 65, 250, 30);
        loginPanel.add(heading);

        JTextField emailField = new JTextField("Email");
        emailField.setForeground(Color.GRAY);
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        emailField.setBounds(140, 120, 270, 35);
        loginPanel.add(emailField);

        emailField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (emailField.getText().equals("Email")) {
                    emailField.setText("");
                    emailField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (emailField.getText().isEmpty()) {
                    emailField.setText("Email");
                    emailField.setForeground(Color.GRAY);
                }
            }
        });

        JPasswordField passwordField = new JPasswordField("Password");
        passwordField.setForeground(Color.GRAY);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setEchoChar((char) 0);
        passwordField.setBounds(140, 170, 270, 35);
        loginPanel.add(passwordField);

        passwordField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).equals("Password")) {
                    passwordField.setText("");
                    passwordField.setEchoChar('•');
                    passwordField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).isEmpty()) {
                    passwordField.setText("Password");
                    passwordField.setEchoChar((char) 0);
                    passwordField.setForeground(Color.GRAY);
                }
            }
        });

        JLabel forgot = new JLabel("Forgot Password?");
        forgot.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        forgot.setForeground(new Color(255, 153, 0));
        forgot.setBounds(330, 210, 120, 20);
        loginPanel.add(forgot);

        forgot.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgot.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                ForgotPassword forgotPage = new ForgotPassword();
                forgotPage.setVisible(true);
            }
        });

        JButton loginBtn = new JButton("Login & Continue");
        loginBtn.setBackground(new Color(255, 102, 0));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setBounds(140, 250, 270, 40);
        loginPanel.add(loginBtn);

        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String email = emailField.getText();
                String password = new String(passwordField.getPassword());

                try {
                    Conn c = new Conn();
                    String query = "SELECT * FROM GGUser WHERE email = ? AND password = ?";
                    PreparedStatement pstmt = c.getConnection().prepareStatement(query);
                    pstmt.setString(1, email);
                    pstmt.setString(2, password);

                    ResultSet rs = pstmt.executeQuery();

                    if (rs.next()) {
                        int userId = rs.getInt("uid");
                        String fullName = rs.getString("full_name");
                        String userEmail = rs.getString("email");
                        String sessionId = UUID.randomUUID().toString();

                        insertLoginHistory(userId, sessionId);
                        ImageIcon icon = new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\success.png"); 
                    	JOptionPane.showMessageDialog(null, "Login successful. Welcome back!", "Success", JOptionPane.PLAIN_MESSAGE, icon);
                        GGHomePage ggHomePage = new GGHomePage(fullName);
                        ggHomePage.setVisible(true);


                        JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(loginPanel);
                        frame.dispose();
                    } else {
                        JOptionPane.showMessageDialog(loginPanel, "Invalid email or password", "Login Error", JOptionPane.ERROR_MESSAGE);
                    }

                    rs.close();
                    pstmt.close();
                    c.getConnection().close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(loginPanel, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JLabel newUserLabel = new JLabel("<html>If you are a new user, <a href=''>Sign Up</a></html>");
        newUserLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        newUserLabel.setBounds(140, 300, 270, 40);
        newUserLabel.setForeground(Color.BLUE);
        newUserLabel.setHorizontalAlignment(SwingConstants.CENTER);
        newUserLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginPanel.add(newUserLabel);

        newUserLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                mainPage.showSignupPanel();
            }
        });

        JLabel confidence = new JLabel("------------Book With Confidence----------");
        confidence.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        confidence.setHorizontalAlignment(SwingConstants.CENTER);
        confidence.setBounds(140, 370, 270, 30);
        loginPanel.add(confidence);

        JLabel review1 = new JLabel("4.5/5   Trip Advisor");
        review1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        review1.setBounds(140, 400, 270, 30);
        review1.setIcon(new ImageIcon(new ImageIcon("C:\\Users\\PREETHI SHREE\\OneDrive\\Pictures\\star.jpg").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        loginPanel.add(review1);

        JLabel review2 = new JLabel("4.4/5   Google");
        review2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        review2.setBounds(140, 430, 270, 30);
        review2.setIcon(new ImageIcon(new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\icons8-google-20.png").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        loginPanel.add(review2);

        JLabel review3 = new JLabel("4.3/5   Reviews.io");
        review3.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        review3.setBounds(140, 460, 270, 30);
        review3.setIcon(new ImageIcon(new ImageIcon("C:\\Users\\PREETHI SHREE\\OneDrive\\Pictures\\star.jpg").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        loginPanel.add(review3);
    }

    private void insertLoginHistory(int userId, String sessionId) {
        try {
            Conn c = new Conn();
            String query = "INSERT INTO UserLoginHistory (uid, session_id, login_time) VALUES (?, ?, ?)";
            PreparedStatement pstmt = c.getConnection().prepareStatement(query);
            pstmt.setInt(1, userId);
            pstmt.setString(2, sessionId);
            pstmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            pstmt.executeUpdate();
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
