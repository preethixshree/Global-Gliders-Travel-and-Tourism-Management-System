package tourism;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import java.util.regex.*;
import java.util.Date;
public class BookHotel extends JFrame {
    private JComboBox<String> packageComboBox, hotelComboBox, hotelTypeComboBox;
    private JDateChooser checkInDateChooser, checkOutDateChooser;
    private JTextField numPersonsField;
    private JTextArea facilitiesTextArea;
    private JButton checkPriceButton, customizeHotelButton, currencyConverterButton,bookButton;
    private JLabel priceLabel,totalPriceLabel;
    private Conn connection;
    private int selectedPackageId;
    private int nightsToStay;
    private boolean isCustomized = false;
    private String currencySymbol = "₹";
    private ArrayList<String> hotelNames = new ArrayList<>();
    private ArrayList<Integer> hotelPrices = new ArrayList<>();
    private int uid = -1;
    private int totalPrice=0;
    public BookHotel() 
    {
        setTitle("Book Your Travel Package");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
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
        Color bgColor = new Color(234, 246, 250);
        Color btnColor = new Color(0, 51, 102);
        Font headingFont = new Font("SansSerif", Font.BOLD, 24);
        Font labelFont = new Font("SansSerif", Font.PLAIN, 16);
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);
        add(mainPanel);
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setPreferredSize(new Dimension(650, 600));
        formPanel.setBackground(bgColor);
        JLabel heading = new JLabel("Book Your Hotel", SwingConstants.CENTER);
        heading.setBounds(200, 20, 400, 30);
        heading.setFont(headingFont);
        formPanel.add(heading);
        int y = 70, spacing = 50;
        JLabel packageLabel = new JLabel("Select Package:");
        packageLabel.setBounds(30, y, 150, 25);
        packageLabel.setFont(labelFont);
        formPanel.add(packageLabel);
        packageComboBox = new JComboBox<>();
        packageComboBox.setBounds(200, y, 200, 25);
        formPanel.add(packageComboBox);
        y += spacing;
        JLabel hotelTypeLabel = new JLabel("Hotel Type:");
        hotelTypeLabel.setBounds(30, y, 150, 25);
        hotelTypeLabel.setFont(labelFont);
        formPanel.add(hotelTypeLabel);
        hotelTypeComboBox = new JComboBox<>(new String[]{"Silver", "Gold", "Bronze"});
        hotelTypeComboBox.setBounds(200, y, 200, 25);
        hotelTypeComboBox.setEnabled(false); 
        formPanel.add(hotelTypeComboBox);
        y += spacing;
        JLabel hotelLabel = new JLabel("Select Hotel:");
        hotelLabel.setBounds(30, y, 150, 25);
        hotelLabel.setFont(labelFont);
        formPanel.add(hotelLabel);
        hotelComboBox = new JComboBox<>();
        hotelComboBox.setBounds(200, y, 200, 25);
        hotelComboBox.setEnabled(true); 
        formPanel.add(hotelComboBox);
        y += spacing;
        JLabel checkInLabel = new JLabel("Check-in Date:");
        checkInLabel.setBounds(30, y, 150, 25);
        checkInLabel.setFont(labelFont);
        formPanel.add(checkInLabel);
        checkInDateChooser = new JDateChooser();
        checkInDateChooser.setBounds(200, y, 200, 25);
        formPanel.add(checkInDateChooser);
        y += spacing;
        JLabel checkOutLabel = new JLabel("Check-out Date:");
        checkOutLabel.setBounds(30, y, 150, 25);
        checkOutLabel.setFont(labelFont);
        formPanel.add(checkOutLabel);
        checkOutDateChooser = new JDateChooser();
        checkOutDateChooser.setBounds(200, y, 200, 25);
        checkOutDateChooser.setEnabled(false); 
        formPanel.add(checkOutDateChooser);
        y += spacing;
        JLabel numPersonsLabel = new JLabel("No. of Persons:");
        numPersonsLabel.setBounds(30, y, 150, 25);
        numPersonsLabel.setFont(labelFont);
        formPanel.add(numPersonsLabel);
        numPersonsField = new JTextField("1");
        numPersonsField.setBounds(200, y, 50, 25);
        formPanel.add(numPersonsField);
        y += spacing;
        JLabel facilitiesLabel = new JLabel("Hotel Facilities:");
        facilitiesLabel.setBounds(30, y, 150, 25);
        facilitiesLabel.setFont(labelFont);
        formPanel.add(facilitiesLabel);
        facilitiesTextArea = new JTextArea();
        facilitiesTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(facilitiesTextArea);
        scrollPane.setBounds(200, y, 300, 60);
        formPanel.add(scrollPane);
        y += 80;
        checkPriceButton = new JButton("Check Price");
        checkPriceButton.setBounds(30, y, 130, 30);
        customizeButton(checkPriceButton, btnColor);
        formPanel.add(checkPriceButton);
        currencyConverterButton = new JButton("Currency Converter");
        currencyConverterButton.setBounds(180, y, 180, 30);
        customizeButton(currencyConverterButton, btnColor);
        formPanel.add(currencyConverterButton);
        customizeHotelButton = new JButton("Customize Hotel");
        customizeHotelButton.setBounds(380, y, 180, 30);
        customizeButton(customizeHotelButton, btnColor);
        formPanel.add(customizeHotelButton);
        y += 50;
        priceLabel = new JLabel("Hotel Price: ₹0");
        priceLabel.setBounds(30, y, 400, 30);
        priceLabel.setFont(labelFont);
        formPanel.add(priceLabel);
        bookButton = new JButton("Book Now");
        bookButton.setBounds(300, y, 180, 30);
        customizeButton(bookButton, btnColor);  
        formPanel.add(bookButton);
        y+=50;
        totalPriceLabel=new JLabel("Total Price:(Packageprice+Hotelprice)");
        totalPriceLabel.setBounds(30,y,400,30);
        totalPriceLabel.setFont(labelFont);
        formPanel.add(totalPriceLabel); 
        JButton pay=new JButton("Pay Now");
        pay.setBounds(300, y, 180, 30);
        customizeButton(pay,btnColor);
        formPanel.add(pay);
        bookButton.addActionListener(e -> {
        	String selectedPackage = (String) packageComboBox.getSelectedItem();
            String selectedHotel = (String) hotelComboBox.getSelectedItem();
            String hotelType = (String) hotelTypeComboBox.getSelectedItem();
            Date checkInDate = checkInDateChooser.getDate();
            Date checkOutDate = checkOutDateChooser.getDate();
            int numPersons = Integer.parseInt(numPersonsField.getText());
            int selectedHotelIndex = hotelComboBox.getSelectedIndex();
            int pricePerNight = hotelPrices.get(selectedHotelIndex);
            int totalPrice = pricePerNight * nightsToStay * numPersons;
            ImageIcon icon = new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\success.png"); 
            String bookingDetails = "<html><b>Hotel booked successfully!</b><br><br>" +
                "Package: " + selectedPackage + "<br>" +
                "Hotel: " + selectedHotel + " (" + hotelType + ")<br>" +
                "Check-in Date: " + checkInDate + "<br>" +
                "Check-out Date: " + checkOutDate + "<br>" +
                "Persons: " + numPersons + "<br>" +
                "Total Price: " + currencySymbol + totalPrice + "<br>" +
                "Facilities: " + getFacilities(selectedHotel, selectedPackageId) + "</html>";
            JOptionPane.showMessageDialog(this, bookingDetails, "Hotel Booking Confirmed", JOptionPane.PLAIN_MESSAGE, icon);
            int bookingId = -1;
            int packagePrice = 0;
            try {
                Conn c = new Conn();
                String fetchBookingQuery = "SELECT booking_id, total_price FROM PackageBookings WHERE uid = ? ORDER BY created_at DESC LIMIT 1";
                PreparedStatement ps = c.prepareStatement(fetchBookingQuery);
                ps.setInt(1, uid); 
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    bookingId = rs.getInt("booking_id");
                    packagePrice = rs.getInt("total_price");
                }
                rs.close();
                ps.close();
                if (bookingId == -1) {
                    JOptionPane.showMessageDialog(null, "Please book a travel package before booking a hotel.");
                    return;
                }
                String insertQuery = "INSERT INTO HotelBooking (uid, booking_id, hotel_type, hotel_name, checkin_date, checkout_date, no_of_persons, total_price) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement insertPs = c.prepareStatement(insertQuery);
                insertPs.setInt(1, uid);
                insertPs.setInt(2, bookingId);
                insertPs.setString(3, hotelType);
                insertPs.setString(4, selectedHotel);  
                insertPs.setDate(5, new java.sql.Date(checkInDate.getTime()));  
                insertPs.setDate(6, new java.sql.Date(checkOutDate.getTime()));  
                insertPs.setInt(7, numPersons);  
                insertPs.setDouble(8, totalPrice);  
                int rows = insertPs.executeUpdate();
                insertPs.close();  
            
                if (rows > 0) {

                    int grandTotal = packagePrice + totalPrice;
                    System.out.println("Total to be paid (package + hotel): ₹" + grandTotal);

                    pay.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            new Payment(grandTotal).setVisible(true);
                        }
                    });
                }
              else {
                    JOptionPane.showMessageDialog(null, "Hotel booking failed.");
                            }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
        });
        mainPanel.add(formPanel, BorderLayout.WEST);
        JLabel imageLabel = new JLabel();
        ImageIcon icon = new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\bookhotel.png");
        imageLabel.setIcon(new ImageIcon(icon.getImage().getScaledInstance(350, 450, Image.SCALE_SMOOTH)));
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBackground(bgColor);
        imagePanel.add(imageLabel, BorderLayout.CENTER);
        mainPanel.add(imagePanel, BorderLayout.CENTER);
        connection = new Conn();
        loadPackageData();
        packageComboBox.addActionListener(e -> {
            loadHotelDetails();
            updateCheckoutDate();
        });
        hotelTypeComboBox.addActionListener(e -> loadHotelDetails());
        checkInDateChooser.addPropertyChangeListener("date", evt -> updateCheckoutDate());
        hotelComboBox.addActionListener(e -> {
            if (hotelComboBox.getSelectedIndex() >= 0) {
                String selectedHotel = hotelNames.get(hotelComboBox.getSelectedIndex());
                facilitiesTextArea.setText(getFacilities(selectedHotel, selectedPackageId));
            }
        });
        checkPriceButton.addActionListener(e -> calculatePrice());
        customizeHotelButton.addActionListener(e -> {
            isCustomized = true; 
            hotelTypeComboBox.setEnabled(true); 
            loadHotelDetails(); 
        });

            currencyConverterButton.addActionListener(e -> {
            CurrencyConverter currencyConverter = new CurrencyConverter();
            currencyConverter.setVisible(true); 
            });
     
 }
    private void customizeButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }
    private void loadPackageData() {
        try (Statement stmt = connection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Packages")) {
            while (rs.next()) {
                packageComboBox.addItem(rs.getString("destination"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private void loadHotelDetails() {
        String packageName = (String) packageComboBox.getSelectedItem();
        String hotelType = isCustomized ? (String) hotelTypeComboBox.getSelectedItem() : "Silver"; 
        if (packageName == null || hotelType == null) return;
        selectedPackageId = getPackageId(packageName);
        hotelComboBox.removeAllItems();
        hotelNames.clear();
        hotelPrices.clear();
        facilitiesTextArea.setText("");
        try (PreparedStatement stmt = connection.getConnection().prepareStatement(
                "SELECT * FROM Hotels WHERE pid = ? AND hotel_type = ?")) {
            stmt.setInt(1, selectedPackageId);
            stmt.setString(2, hotelType); 
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String name = rs.getString("hotel_name");
                hotelNames.add(name);
                hotelPrices.add(rs.getInt("price_per_night"));
                hotelComboBox.addItem(name);
            }

            if (!hotelNames.isEmpty()) {
                hotelComboBox.setSelectedIndex(0);
                if (!isCustomized) {
                    facilitiesTextArea.setText(getFacilities(hotelNames.get(0), selectedPackageId));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private String getFacilities(String hotelName, int pid) {
        try (PreparedStatement stmt = connection.getConnection().prepareStatement(
                "SELECT hofferings FROM Hotels WHERE hotel_name = ? AND pid = ?")) {
            stmt.setString(1, hotelName);
            stmt.setInt(2, pid);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("hofferings");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "";
    }
    private int getPackageId(String packageName) {
        try (PreparedStatement ps = connection.getConnection().prepareStatement("SELECT pid, package_duration, trip_type FROM Packages WHERE destination = ?")) {
            ps.setString(1, packageName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String packageDuration = rs.getString("package_duration");
                    String tripType = rs.getString("trip_type");
                    nightsToStay = extractNights(packageDuration);  
                    updateCurrencySymbolBasedOnPackageType(tripType);
                    return rs.getInt("pid");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    private void updateCurrencySymbolBasedOnPackageType(String tripType) {
        if ("Domestic".equalsIgnoreCase(tripType)) {
            currencySymbol = "₹";
        } else if ("International".equalsIgnoreCase(tripType)) {
            currencySymbol = "$";
        }
    }
    private int extractNights(String duration) {
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(duration);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group());
        }
        return 1;
    }
    private void calculatePrice() { 
        Date checkInDate = checkInDateChooser.getDate();
        Date checkOutDate = checkOutDateChooser.getDate();
        if (checkInDate == null || checkOutDate == null) {
            JOptionPane.showMessageDialog(this, "Please select both check-in and check-out dates.");
            return;
        }
        long diffInMillis = checkOutDate.getTime() - checkInDate.getTime();
        nightsToStay = (int) (diffInMillis / (1000 * 60 * 60 * 24));
        if (nightsToStay <= 0) {
            JOptionPane.showMessageDialog(this, "Check-out date must be after check-in date.");
            return;
        }
        int numPersons = 0;
        try {
            numPersons = Integer.parseInt(numPersonsField.getText());
            if (numPersons <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number of persons.");
            return;
        }
        int selectedHotelIndex = hotelComboBox.getSelectedIndex();
        if (selectedHotelIndex < 0 || selectedHotelIndex >= hotelPrices.size()) {
            JOptionPane.showMessageDialog(this, "Invalid hotel selection.");
            return;
        }
        int pricePerNight = hotelPrices.get(selectedHotelIndex);
        if (pricePerNight <= 0) {
            JOptionPane.showMessageDialog(this, "Invalid price for the selected hotel.");
            return;
        }
        int totalHotelPrice = pricePerNight * nightsToStay * numPersons;
        priceLabel.setText("Hotel Price: " + currencySymbol + totalHotelPrice);
    }
    private void updateCheckoutDate() {
        Date checkInDate = checkInDateChooser.getDate();
        if (checkInDate != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(checkInDate);
            calendar.add(Calendar.DATE, nightsToStay);
            checkOutDateChooser.setDate(calendar.getTime());
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BookHotel().setVisible(true));
    }
}