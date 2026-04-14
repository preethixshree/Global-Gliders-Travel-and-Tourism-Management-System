package tourism;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.util.Random;

public class ForgotPassword extends JFrame {

    private JTextField emailField;
    private JTextField resetCodeField;
    private JPasswordField newPasswordField;

    private JLabel statusLabel;
    private JLabel resetCodeLabel;
    private JLabel newPasswordLabel;

    private JButton sendCodeButton;
    private JButton verifyButton;

    private String resetCode;

    public ForgotPassword() {
        setTitle("Forgot Password");
        setSize(450, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        add(panel);

        JLabel heading = new JLabel("Forgot Password?");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(new Color(255, 102, 0));
        heading.setBounds(130, 20, 250, 30);
        panel.add(heading);

        emailField = new JTextField();
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        emailField.setBounds(70, 80, 300, 35);
        panel.add(emailField);

        JLabel emailLabel = new JLabel("Enter your registered email:");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        emailLabel.setBounds(70, 60, 250, 20);
        panel.add(emailLabel);

        sendCodeButton = new JButton("Send Reset Code");
        sendCodeButton.setBounds(70, 130, 300, 35);
        sendCodeButton.setBackground(new Color(255, 102, 0));
        sendCodeButton.setForeground(Color.WHITE);
        sendCodeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(sendCodeButton);

        resetCodeLabel = new JLabel("Enter reset code:");
        resetCodeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        resetCodeLabel.setBounds(70, 180, 250, 20);
        resetCodeLabel.setVisible(false);
        panel.add(resetCodeLabel);

        resetCodeField = new JTextField();
        resetCodeField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        resetCodeField.setBounds(70, 200, 300, 35);
        resetCodeField.setVisible(false);
        panel.add(resetCodeField);

        newPasswordLabel = new JLabel("Enter new password:");
        newPasswordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        newPasswordLabel.setBounds(70, 250, 250, 20);
        newPasswordLabel.setVisible(false);
        panel.add(newPasswordLabel);

        newPasswordField = new JPasswordField();
        newPasswordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        newPasswordField.setBounds(70, 270, 300, 35);
        newPasswordField.setVisible(false);
        panel.add(newPasswordField);

        verifyButton = new JButton("Verify & Reset Password");
        verifyButton.setBounds(70, 320, 300, 35);
        verifyButton.setBackground(new Color(34, 139, 34));
        verifyButton.setForeground(Color.WHITE);
        verifyButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        verifyButton.setVisible(false);
        panel.add(verifyButton);

        statusLabel = new JLabel("");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(255, 102, 0));
        statusLabel.setBounds(70, 370, 350, 40);
        panel.add(statusLabel);


        sendCodeButton.addActionListener(e -> {
            String email = emailField.getText().trim();
            if (email.isEmpty()) {
                statusLabel.setText("Please enter your email.");
                return;
            }

            resetCode = generateResetCode();
            statusLabel.setText("<html>Reset code sent to email.<br>(Reset Code: " + resetCode + ")</html>");

            resetCodeLabel.setVisible(true);
            resetCodeField.setVisible(true);
            newPasswordLabel.setVisible(true);
            newPasswordField.setVisible(true);
            verifyButton.setVisible(true);
        });

        verifyButton.addActionListener(e -> {
            String enteredCode = resetCodeField.getText().trim();
            String newPassword = new String(newPasswordField.getPassword()).trim();
            String email = emailField.getText().trim();

            if (enteredCode.isEmpty() || newPassword.isEmpty()) {
                statusLabel.setText("Please fill all fields.");
                return;
            }

            if (enteredCode.equals(resetCode)) {
                boolean updated = updatePassword(email, newPassword);
                if (updated) {
                    statusLabel.setText("<html>Password reset successful!<br>You can now login with the new password.</html>");
                } else {
                    statusLabel.setText("Email not found or update failed.");
                }
            } else {
                statusLabel.setText("Invalid reset code. Try again.");
            }
        });
    }

    private boolean updatePassword(String email, String newPassword) {
        try {
            Conn c = new Conn();
            String sql = "UPDATE GGUser SET password = ? WHERE email = ?";
            PreparedStatement pstmt = c.prepareStatement(sql);
            pstmt.setString(1, newPassword); 
            pstmt.setString(2, email);
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private String generateResetCode() {
        Random rand = new Random();
        return String.valueOf(100000 + rand.nextInt(900000)); 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ForgotPassword frame = new ForgotPassword();
            frame.setVisible(true);
        });
    }
}
