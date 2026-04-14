package tourism;

import javax.swing.*;
import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;
import java.sql.Date;
import java.util.List;

public class BookPackage extends JFrame implements ActionListener {

    JComboBox<String> tripTypeCombo, themeCombo, packageCombo;
    JTextField personsField;
    JButton checkPriceBtn, bookBtn, viewhotelBtn, currencyConverterBtn;
    JLabel priceLabel, endDateLabel, offersLabel, activitiesLabel;
    JDateChooser startDateChooser, endDateChooser;

    Map<String, List<String>> domesticThemes = new HashMap<>();
    Map<String, List<String>> internationalThemes = new HashMap<>();
    Map<String, Integer> packagePrices = new HashMap<>();
    Map<String, String[]> packageDurations = new HashMap<>();
    Map<String, String> packageActivities = new HashMap<>();

    private Conn dbConnection;

    // Variables to store selections
    private String selectedTripType;
    private String selectedTheme;
    private String selectedPackage;
    private java.util.Date selectedStartDate;
    private java.util.Date selectedEndDate;
    private int selectedPersons;
    private int calculatedPrice;

    private int uid = -1;

    BookPackage() {
        setTitle("Book Your Travel Package");
        setBounds(300, 50, 1100, 650);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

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

        dbConnection = new Conn();
        Connection conn = dbConnection.getConnection();

        initData(conn);

        JLabel title = new JLabel("Book a Travel Package");
        title.setFont(new Font("Tahoma", Font.BOLD, 28));
        title.setBounds(300, 20, 400, 40);
        add(title);

        JLabel tripTypeLabel = new JLabel("Trip Type:");
        tripTypeLabel.setBounds(50, 100, 150, 25);
        add(tripTypeLabel);

        tripTypeCombo = new JComboBox<>(new String[]{"Domestic", "International"});
        tripTypeCombo.setBounds(200, 100, 200, 25);
        add(tripTypeCombo);

        JLabel themeLabel = new JLabel("Theme:");
        themeLabel.setBounds(50, 150, 150, 25);
        add(themeLabel);

        themeCombo = new JComboBox<>();
        themeCombo.setBounds(200, 150, 300, 25);
        add(themeCombo);

        JLabel packageLabel = new JLabel("Package:");
        packageLabel.setBounds(50, 200, 150, 25);
        add(packageLabel);

        packageCombo = new JComboBox<>();
        packageCombo.setBounds(200, 200, 300, 25);
        add(packageCombo);

        JLabel personsLabel = new JLabel("No. of Persons:");
        personsLabel.setBounds(50, 250, 150, 25);
        add(personsLabel);

        personsField = new JTextField();
        personsField.setBounds(200, 250, 100, 25);
        add(personsField);

        JLabel startDateLabel = new JLabel("Start Date:");
        startDateLabel.setBounds(50, 300, 150, 25);
        add(startDateLabel);

        startDateChooser = new JDateChooser();
        startDateChooser.setBounds(200, 300, 200, 25);
        startDateChooser.addPropertyChangeListener("date", e -> updateEndDate());
        add(startDateChooser);

        endDateLabel = new JLabel("End Date:");
        endDateLabel.setBounds(50, 350, 150, 25);
        add(endDateLabel);

        endDateChooser = new JDateChooser();
        endDateChooser.setBounds(200, 350, 200, 25);
        endDateChooser.setEnabled(false);
        add(endDateChooser);

        offersLabel = new JLabel("Offers Included:");
        offersLabel.setBounds(50, 400, 500, 25);
        add(offersLabel);

        activitiesLabel = new JLabel("Activities:");
        activitiesLabel.setBounds(50, 430, 500, 25);
        add(activitiesLabel);

        checkPriceBtn = new JButton("Check Price");
        checkPriceBtn.setBounds(50, 480, 150, 30);
        styleButton(checkPriceBtn);
        add(checkPriceBtn);

        priceLabel = new JLabel("Total Price: ");
        priceLabel.setBounds(220, 480, 300, 30);
        add(priceLabel);

        viewhotelBtn = new JButton("View Hotel");
        viewhotelBtn.setBounds(50, 540, 150, 30);
        styleButton(viewhotelBtn);
        add(viewhotelBtn);

        bookBtn = new JButton("Book");
        bookBtn.setBounds(250, 540, 150, 30);
        styleButton(bookBtn);
        add(bookBtn);

        currencyConverterBtn = new JButton("Currency Converter");
        currencyConverterBtn.setBounds(350, 480, 170, 30);
        styleButton(currencyConverterBtn);
        add(currencyConverterBtn);

        JLabel imgPlaceholder = new JLabel();
        imgPlaceholder.setBounds(700, 100, 300, 450);
        imgPlaceholder.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(imgPlaceholder);

        ImageIcon icon = new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\bookpackage.png");
        Image scaledImage = icon.getImage().getScaledInstance(300, 450, Image.SCALE_SMOOTH);
        imgPlaceholder.setIcon(new ImageIcon(scaledImage));

        tripTypeCombo.addActionListener(this);
        themeCombo.addActionListener(this);
        packageCombo.addActionListener(this);
        checkPriceBtn.addActionListener(this);
        bookBtn.addActionListener(this);
        viewhotelBtn.addActionListener(this);
        currencyConverterBtn.addActionListener(this);
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(0, 51, 102));
        button.setForeground(Color.WHITE);
    }

    private void initData(Connection conn) {
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT * FROM Packages")) {
            while (rs.next()) {
            	int pid=rs.getInt("pid");
                String tripType = rs.getString("trip_type");
                String theme = rs.getString("theme");
                String destination = rs.getString("destination");
                String duration = rs.getString("package_duration");
                String activities = rs.getString("activities");
                int price = rs.getInt("price");

                Map<String, List<String>> themesMap = tripType.equals("Domestic") ? domesticThemes : internationalThemes;
                themesMap.putIfAbsent(theme, new ArrayList<>());
                themesMap.get(theme).add(destination);

                packagePrices.put(destination, price);
                packageDurations.put(destination, duration.split(" / "));
                packageActivities.put(destination, activities);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateEndDate() {
        selectedPackage = (String) packageCombo.getSelectedItem();
        if (selectedPackage != null && startDateChooser.getDate() != null && packageDurations.containsKey(selectedPackage)) {
            String[] duration = packageDurations.get(selectedPackage);
            int days = extractDaysFromDuration(duration[0]);

            Calendar cal = Calendar.getInstance();
            cal.setTime(startDateChooser.getDate());
            cal.add(Calendar.DAY_OF_MONTH, days);
            endDateChooser.setDate(cal.getTime());
        }

        String activities = packageActivities.getOrDefault(selectedPackage, "Not Available");
        offersLabel.setText("Offers Included: Hotel + Sightseeing + Meals");
        activitiesLabel.setText("Activities: " + activities);
    }

    private int extractDaysFromDuration(String duration) {
        try {
            return Integer.parseInt(duration.split(" ")[0]);
        } catch (Exception ex) {
            ex.printStackTrace();
            return 0;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == tripTypeCombo) {
            selectedTripType = (String) tripTypeCombo.getSelectedItem();
            themeCombo.removeAllItems();
            Map<String, List<String>> map = selectedTripType.equals("Domestic") ? domesticThemes : internationalThemes;
            for (String theme : map.keySet()) themeCombo.addItem(theme);
        } else if (src == themeCombo) {
            selectedTheme = (String) themeCombo.getSelectedItem();
            selectedTripType = (String) tripTypeCombo.getSelectedItem();
            packageCombo.removeAllItems();
            Map<String, List<String>> map = selectedTripType.equals("Domestic") ? domesticThemes : internationalThemes;
            if (selectedTheme != null && map.containsKey(selectedTheme)) {
                for (String destination : map.get(selectedTheme)) {
                    packageCombo.addItem(destination);
                }
            }
        } else if (src == packageCombo) {
            selectedPackage = (String) packageCombo.getSelectedItem();
            updateEndDate();
        } else if (src == checkPriceBtn) {
            try {
                selectedPersons = Integer.parseInt(personsField.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number of persons.");
                return;
            }
            int pricePerPerson = packagePrices.getOrDefault(selectedPackage, 0);
            calculatedPrice = pricePerPerson * selectedPersons;

            String currencySymbol = selectedTripType.equals("Domestic") ? "₹" : "$";
            priceLabel.setText("Total Price: " + currencySymbol + calculatedPrice);
        }         
        else if (src == bookBtn) {
            selectedStartDate = startDateChooser.getDate();
            selectedEndDate = endDateChooser.getDate();
            try {
                selectedPersons = Integer.parseInt(personsField.getText());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number of persons.");
                return;
            }

            if (uid == -1 || selectedTripType == null || selectedTheme == null || selectedPackage == null ||
                    selectedStartDate == null || selectedEndDate == null || selectedPersons <= 0 || calculatedPrice <= 0) {
                JOptionPane.showMessageDialog(this, "Please fill in all details and check price before booking.");
                return;
            }
            if (!isUserProfileComplete(uid)) {
                JOptionPane.showMessageDialog(this, "Please complete your profile details before booking.");
                return;
            }
            ImageIcon icon = new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\success.png"); 

            String message = "<html><b>Package booked successfully!</b><br><br>" +
                "User ID: " + uid + "<br>" +
                "Trip Type: " + selectedTripType + "<br>" +
                "Theme: " + selectedTheme + "<br>" +
                "Package: " + selectedPackage + "<br>" +
                "Start Date: " + selectedStartDate + "<br>" +
                "End Date: " + selectedEndDate + "<br>" +
                "No. of Persons: " + selectedPersons + "<br>" +
                "Total Price: " + calculatedPrice + "</html>";
            
            JOptionPane.showMessageDialog(this, message, "Booking Confirmed", JOptionPane.PLAIN_MESSAGE, icon);
            try {
                Conn db = new Conn();
                Connection con = db.getConnection();

                String insertBooking = "INSERT INTO PackageBookings (uid, trip_type, theme, package_name, start_date, end_date, no_of_persons, total_price) " +
                                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(insertBooking, Statement.RETURN_GENERATED_KEYS);
                pst.setInt(1, uid);
                pst.setString(2, selectedTripType);
                pst.setString(3, selectedTheme);
                pst.setString(4, selectedPackage);
                pst.setDate(5, new java.sql.Date(selectedStartDate.getTime()));
                pst.setDate(6, new java.sql.Date(selectedEndDate.getTime()));
                pst.setInt(7, selectedPersons);
                pst.setBigDecimal(8, new BigDecimal(calculatedPrice));
                pst.executeUpdate();

                ResultSet rs = pst.getGeneratedKeys();
                int bookingId = rs.next() ? rs.getInt(1) : 0;
                pst.close(); rs.close();

                if (bookingId == 0) throw new SQLException("Booking ID not generated.");

                int pid = 0;
                PreparedStatement pidStmt = con.prepareStatement("SELECT pid FROM Packages WHERE destination = ?");
                pidStmt.setString(1, selectedPackage);
                ResultSet pidRs = pidStmt.executeQuery();
                if (pidRs.next()) pid = pidRs.getInt("pid");
                pidStmt.close(); pidRs.close();

                if (pid == 0) throw new SQLException("Package ID not found.");

                int advisorId = 0;
                PreparedStatement advStmt = con.prepareStatement("SELECT advisor_id FROM TripAdvisors WHERE pid = ?");
                advStmt.setInt(1, pid);
                ResultSet advRs = advStmt.executeQuery();
                if (advRs.next()) advisorId = advRs.getInt("advisor_id");
                advStmt.close(); advRs.close();

                if (advisorId == 0) throw new SQLException("Advisor not found for this package.");

                PreparedStatement drvStmt = con.prepareStatement(
                    "SELECT driver_id, vehicle_capacity FROM DriverVehicle WHERE pid = ? ORDER BY vehicle_capacity ASC");
                drvStmt.setInt(1, pid);
                ResultSet drvRs = drvStmt.executeQuery();

                boolean assigned = false;
                while (drvRs.next()) {
                    int driverId = drvRs.getInt("driver_id");
                    int capacity = drvRs.getInt("vehicle_capacity");

                    if (selectedPersons <= capacity) {
                        PreparedStatement assignStmt = con.prepareStatement(
                            "INSERT INTO BookingAssignments (booking_id, advisor_id, driver_id) VALUES (?, ?, ?)");
                        assignStmt.setInt(1, bookingId);
                        assignStmt.setInt(2, advisorId);
                        assignStmt.setInt(3, driverId);
                        assigned = assignStmt.executeUpdate() > 0;
                        assignStmt.close();
                        break;
                    }
                }
                drvStmt.close(); drvRs.close();

                if (assigned) {
                    System.out.println("✅ Advisor and Driver assigned.");
                } else {
                    System.out.println("⚠️ No suitable driver found.");
                }

                con.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error during booking: " + ex.getMessage());
            }

        } else if (src == viewhotelBtn) {
            new ViewHotel().setVisible(true);
        } else if (src == currencyConverterBtn) {
            new CurrencyConverter().setVisible(true);
        }
    }
    private boolean isUserProfileComplete(int uid) {
        String query = "SELECT * FROM UserProfileDetails WHERE uid = ? " +
                       "AND id_proof_type IS NOT NULL AND id_number IS NOT NULL " +
                       "AND name IS NOT NULL AND gender IS NOT NULL " +
                       "AND dob IS NOT NULL AND country IS NOT NULL " +
                       "AND address IS NOT NULL AND phone IS NOT NULL " +
                       "AND email IS NOT NULL";

        try {
            Conn dbConnection = new Conn(); 
            Connection conn = dbConnection.getConnection(); 

            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setInt(1, uid);
                ResultSet rs = pst.executeQuery();
                return rs.next(); 
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BookPackage().setVisible(true));
    }
}
