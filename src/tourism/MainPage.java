package tourism;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainPage {
    JFrame frame;
    JPanel rightPanel;

    public MainPage() {
        frame = new JFrame("Login / Signup");
        frame.setSize(1100, 550);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        
        ImageIcon bgIcon = new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\gg2.png");
        Image bgImage = bgIcon.getImage().getScaledInstance(550, 750, Image.SCALE_SMOOTH);
        JLabel bgLabel = new JLabel(new ImageIcon(bgImage));
        bgLabel.setBounds(0, 0, 550, 750);
        frame.add(bgLabel);

        
        rightPanel = new JPanel();
        rightPanel.setBounds(550, 0, 550, 750);
        rightPanel.setLayout(null);
        rightPanel.setBackground(Color.WHITE);
        frame.add(rightPanel);

        showLoginPanel();
        frame.setVisible(true);
    }
    public void showLoginPanel() {
        rightPanel.removeAll();
        LoginPage loginUI = new LoginPage(this);
        loginUI.build(rightPanel);
        rightPanel.revalidate();
        rightPanel.repaint();
    }

    public void showSignupPanel() {
        rightPanel.removeAll();
        SignupPage signupUI = new SignupPage(this);
        signupUI.build(rightPanel);
        rightPanel.revalidate();
        rightPanel.repaint();
    }

    public static void main(String[] args) {
        new MainPage();
    }
}
