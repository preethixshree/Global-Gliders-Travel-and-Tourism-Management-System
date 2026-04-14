package tourism;

import javax.swing.*;
import java.awt.*;

public class Destination extends JFrame implements Runnable {

    JLabel[] labels = new JLabel[22];
    String[] titles = {
        "Domestic: Manali & Shimla", "Domestic: Ooty & Kodaikanal", "Domestic: Mcleodganj", "Domestic: Dal Lake", "Domestic: Ladakh Adventure", "Domestic: Goa",
        "Domestic: Taj Mahal", "Domestic: Humayun’s Tomb", "Domestic: Stone Chariot", "Domestic: India Gate", "Domestic: Mysore Palace", "Domestic: Dashashwamedh Ghat",
        "International: Bali, Indonesia", "International: Maldives", "International: Phuket, Thailand", "International: Mauritius",
        "International: Paris, France", "International: Rome, Italy", "International: Kyoto, Japan", "International: Athens, Greece",
        "International: Queenstown, New Zealand", "International: Banff National Park, Canada"
    };

    Thread th;
    JButton vp;
    JLabel mainTitle;

    public Destination() {
    	setTitle("Destinations"); 
        setBounds(400, 100, 900, 700);
        getContentPane().setBackground(new Color(220, 250, 250));
        setLayout(null);

        for (int i = 0; i < 22; i++) {
            labels[i] = createImageLabel("/icons/dest" + (i + 1) + ".jpg", titles[i]);
            if (labels[i] != null) {
                labels[i].setVisible(false);
                add(labels[i]);
            }
        }

        vp = new JButton("View Package");
        vp.setBounds(700, 600, 150, 40);
        vp.setBackground(Color.WHITE);
        vp.setForeground(Color.BLACK);
        vp.setFont(new Font("Tahoma", Font.BOLD, 14));
        add(vp);
        getContentPane().setComponentZOrder(vp, 0); 
        vp.addActionListener(e -> new ViewPackage().setVisible(true));

        th = new Thread(this);
        th.start();
    }

    public void run() {
        try {
            for (int i = 0; i < labels.length; i++) {
                if (labels[i] != null) {
                    labels[i].setVisible(true);
                    Thread.sleep(2800);
                    labels[i].setVisible(false);
                }
            }
            this.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private JLabel createImageLabel(String path, String titleText) {
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(path));
            Image scaledImage = icon.getImage().getScaledInstance(900, 700, Image.SCALE_DEFAULT);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);

            JLabel imageLabel = new JLabel(scaledIcon);
            imageLabel.setBounds(0, 0, 900, 700);
            imageLabel.setLayout(null);

            JLabel title = new JLabel(titleText, SwingConstants.CENTER);
            title.setForeground(Color.WHITE);
            title.setFont(new Font("Tahoma", Font.BOLD, 24));
            title.setBounds(0, 600, 900, 40);
            title.setOpaque(true);
            title.setBackground(new Color(0, 0, 0, 150));

            imageLabel.add(title);
            return imageLabel;
        } catch (Exception e) {
            System.err.println("❌ Failed to load image: " + path);
            return null;
        }
    }

    public static void main(String[] args) {
        new Destination().setVisible(true);
    }
}
