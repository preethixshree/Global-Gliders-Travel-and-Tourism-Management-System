package tourism;

import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GGHomePage extends JFrame implements ActionListener {

    JPanel sidebar;
    JButton viewPackage, bookPackage, viewHotel, bookHotel, destinations,myprofile,myBookings;
    JButton payment, currencyConverter, travelItinerary, feedbackRatings, bookingInvoice;
    JButton profileIcon;
    JLabel emailLabel;
    JPopupMenu profileMenu;
    String username;

    GGHomePage(String username) {
        this.username = username; 
        setTitle("Global Gliders Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        
        sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(10, 1, 0, 10)); 
        sidebar.setBackground(new Color(0, 0, 102));
        sidebar.setPreferredSize(new Dimension(250, getHeight()));

        
        viewPackage = createSidebarButton("View Package", 0, 0, 250, 50);
        bookPackage = createSidebarButton("Book Package", 0, 0, 250, 50);
        viewHotel = createSidebarButton("View Hotels", 0, 0, 250, 50);
        bookHotel = createSidebarButton("Book Hotel", 0, 0, 250, 50);
        destinations = createSidebarButton("Destinations", 0, 0, 250, 50);
        payment = createSidebarButton("Payment", 0, 0, 250, 50);
        currencyConverter = createSidebarButton("Currency Converter", 0, 0, 250, 50);
        travelItinerary = createSidebarButton("Travel Itinerary", 0, 0, 250, 50);
        bookingInvoice = createSidebarButton("Booking Invoice", 0, 0, 250, 50);
        feedbackRatings = createSidebarButton("FAQ & Ratings", 0, 0, 250, 50);

        // Add to sidebar
        sidebar.add(viewPackage);
        sidebar.add(bookPackage);
        sidebar.add(viewHotel);
        sidebar.add(bookHotel);
        sidebar.add(destinations);
        sidebar.add(payment);
        sidebar.add(currencyConverter);
        sidebar.add(travelItinerary);
        sidebar.add(bookingInvoice);
        sidebar.add(feedbackRatings);

        add(sidebar, BorderLayout.WEST);


       
        JLabel background = new JLabel();
        background.setLayout(new BorderLayout());
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/icons/welcome.png"));
            Image scaledImage = icon.getImage().getScaledInstance(1400, 800, Image.SCALE_SMOOTH);
            background.setIcon(new ImageIcon(scaledImage));
        } catch (Exception e) {
            System.out.println("Background image not found.");
        }
        add(background, BorderLayout.CENTER);

      
        JPanel topRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topRightPanel.setBackground(Color.WHITE);
        emailLabel = new JLabel("Hi, " + username); // Display username
        emailLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        profileIcon = new JButton("\uD83D\uDC64");
        profileIcon.setFocusPainted(false);
        profileIcon.setContentAreaFilled(false);
        profileIcon.setBorderPainted(false);
        profileMenu = new JPopupMenu();
        JMenuItem myprofile = new JMenuItem("My Profile");
        JMenuItem myBookings = new JMenuItem("My Bookings");
        JMenuItem logout = new JMenuItem("Logout");
        profileMenu.add(myprofile);
        profileMenu.add(myBookings);
        profileMenu.add(logout);
        profileIcon.addActionListener(e -> profileMenu.show(profileIcon, 0, profileIcon.getHeight()));
        topRightPanel.add(emailLabel);
        topRightPanel.add(profileIcon);
        background.add(topRightPanel, BorderLayout.NORTH);

       
        viewPackage.addActionListener(this);
        bookPackage.addActionListener(this);
        viewHotel.addActionListener(this);
        bookHotel.addActionListener(this);
        destinations.addActionListener(this);
        payment.addActionListener(this);
        currencyConverter.addActionListener(this);
        travelItinerary.addActionListener(this);
        feedbackRatings.addActionListener(this);
        bookingInvoice.addActionListener(this);


        myBookings.addActionListener(e -> new MyBookings(username));
        myprofile.addActionListener(e -> new MyProfile().setVisible(true));

        logout.addActionListener(e -> {
            try {
                Conn c = new Conn();
                int uid = -1;
                PreparedStatement getUid = c.prepareStatement("SELECT uid FROM GGUser WHERE full_name = ?");
                getUid.setString(1, username);
                ResultSet rs = getUid.executeQuery();
                if (rs.next()) {
                    uid = rs.getInt("uid");
                }
                rs.close(); getUid.close();

                if (uid != -1) {
                    PreparedStatement pst = c.prepareStatement("UPDATE UserLoginHistory SET logout_time = NOW() WHERE uid = ? AND logout_time IS NULL ORDER BY login_time DESC LIMIT 1");
                    pst.setInt(1, uid);
                    pst.executeUpdate();
                    pst.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            JOptionPane.showMessageDialog(this, "Logging out...");
            dispose();
        });


        setVisible(true);
    }

    
    public void actionPerformed(ActionEvent ae) {
        JButton source = (JButton) ae.getSource();

        if (source == viewPackage) {
            new ViewPackage().setVisible(true);
        }
        else if (source == bookPackage) {
            new BookPackage().setVisible(true);
        } else if (source == viewHotel) {
            new ViewHotel().setVisible(true);
        } else if (source == bookHotel) {
            new BookHotel().setVisible(true);
        } else if (source == payment) {
        	new Payment(0);  
        } else if (source == travelItinerary) {
            new TravelItinerary().setVisible(true);
        } else if (source == feedbackRatings) {
            new SupportFAQ().setVisible(true);
        } else if (source == bookingInvoice) {
            new BookInvoice().setVisible(true);
        } else if (source == destinations) {
            new Destination().setVisible(true);
        } else if (source == currencyConverter) {
            new CurrencyConverter().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, source.getText() + " clicked.");
        }
    }

    private JButton createSidebarButton(String text, int x, int y, int width, int height) {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setBackground(new Color(129, 212, 250)); 
        button.setForeground(Color.BLACK);             
        button.setFont(new Font("Tahoma", Font.BOLD, 14)); 
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2)); 
        return button;
    }


    public static void main(String[] args) {
        new GGHomePage("User").setVisible(true);
    }
}
