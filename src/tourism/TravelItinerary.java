package tourism;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class TravelItinerary extends JFrame {

    public TravelItinerary() {
        setTitle("Your Travel Itinerary");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        JLabel header = new JLabel("Travel Itinerary", SwingConstants.CENTER);
        header.setFont(new Font("Tahoma", Font.BOLD, 28));
        header.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        mainPanel.add(header, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));

        try {
            Conn c = new Conn();

            int uid = -1;
            String uidQuery = "SELECT uid FROM UserLoginHistory WHERE logout_time IS NULL ORDER BY login_time DESC LIMIT 1";
            PreparedStatement pstUid = c.prepareStatement(uidQuery);
            ResultSet rsUid = pstUid.executeQuery();
            if (rsUid.next()) {
                uid = rsUid.getInt("uid");
            } else {
                JOptionPane.showMessageDialog(null, "No active session found. Please log in.");
                return;
            }
            rsUid.close();
            pstUid.close();

            int bookingId = -1;
            String bookingQuery = "SELECT booking_id, trip_type, theme, package_name, start_date, end_date FROM PackageBookings WHERE uid = ? ORDER BY created_at DESC LIMIT 1";
            PreparedStatement pstBooking = c.prepareStatement(bookingQuery);
            pstBooking.setInt(1, uid);
            ResultSet rsBooking = pstBooking.executeQuery();
            String tripType = "", theme = "", packageName = "", startDate = "", endDate = "";
            if (rsBooking.next()) {
                bookingId = rsBooking.getInt("booking_id");
                tripType = rsBooking.getString("trip_type");
                theme = rsBooking.getString("theme");
                packageName = rsBooking.getString("package_name");
                startDate = rsBooking.getDate("start_date").toString();
                endDate = rsBooking.getDate("end_date").toString();
            }else {
                JOptionPane.showMessageDialog(null, "You haven't made any bookings.\nMake a Booking!");
                
            }
            rsBooking.close();
            pstBooking.close();

            addSection(contentPanel, "Package Details", new String[]{
                    "Package Name: " + packageName,
                    "Trip Type: " + tripType,
                    "Theme: " + theme,
                    "Start Date: " + startDate,
                    "End Date: " + endDate
            });

            String hotelQuery = "SELECT hotel_type, hotel_name, checkin_date, checkout_date FROM HotelBooking WHERE booking_id = ?";
            PreparedStatement pstHotel = c.prepareStatement(hotelQuery);
            pstHotel.setInt(1, bookingId);
            ResultSet rsHotel = pstHotel.executeQuery();
            if (rsHotel.next()) {
                String hotelType = rsHotel.getString("hotel_type");
                String hotelName = rsHotel.getString("hotel_name");
                String checkinDate = rsHotel.getDate("checkin_date").toString();
                String checkoutDate = rsHotel.getDate("checkout_date").toString();
                addSection(contentPanel, "Hotel Information", new String[]{
                        "Hotel Category: " + hotelType,
                        "Hotel Name: " + hotelName,
                        "Check-in Date: " + checkinDate,
                        "Check-out Date: " + checkoutDate
                });
            } else {
                addSection(contentPanel, "Hotel Information", new String[]{
                        "No hotel booking information available."
                });
            }
            rsHotel.close();
            pstHotel.close();

            String assignmentQuery = "SELECT advisor_id, driver_id FROM BookingAssignments WHERE booking_id = ?";
            PreparedStatement pstAssignment = c.prepareStatement(assignmentQuery);
            pstAssignment.setInt(1, bookingId);
            ResultSet rsAssignment = pstAssignment.executeQuery();
            if (rsAssignment.next()) {
                int advisorId = rsAssignment.getInt("advisor_id");
                int driverId = rsAssignment.getInt("driver_id");

                String advisorQuery = "SELECT advisor_name, advisor_contact FROM TripAdvisors WHERE advisor_id = ?";
                PreparedStatement pstAdvisor = c.prepareStatement(advisorQuery);
                pstAdvisor.setInt(1, advisorId);
                ResultSet rsAdvisor = pstAdvisor.executeQuery();
                String advisorName = "", advisorContact = "";
                if (rsAdvisor.next()) {
                    advisorName = rsAdvisor.getString("advisor_name");
                    advisorContact = rsAdvisor.getString("advisor_contact");
                }
                rsAdvisor.close();
                pstAdvisor.close();

                String driverQuery = "SELECT driver_name, driver_contact, vehicle_type FROM DriverVehicle WHERE driver_id = ?";
                PreparedStatement pstDriver = c.prepareStatement(driverQuery);
                pstDriver.setInt(1, driverId);
                ResultSet rsDriver = pstDriver.executeQuery();
                String driverName = "", driverContact = "", vehicleType = "";
                if (rsDriver.next()) {
                    driverName = rsDriver.getString("driver_name");
                    driverContact = rsDriver.getString("driver_contact");
                    vehicleType = rsDriver.getString("vehicle_type");
                }
                rsDriver.close();
                pstDriver.close();

                addSection(contentPanel, "Assigned Staff", new String[]{
                        "Tour Guide: " + advisorName,
                        "Contact: " + advisorContact,
                        "Driver: " + driverName,
                        "Vehicle: " + vehicleType
                });
            } else {
                addSection(contentPanel, "Assigned Staff", new String[]{
                        "No staff assigned for this booking."
                });
            }
            rsAssignment.close();
            pstAssignment.close();

            String activitiesQuery = "SELECT activities FROM Packages WHERE trip_type = ? AND theme = ? AND destination = ?";
            PreparedStatement pstActivities = c.prepareStatement(activitiesQuery);
            pstActivities.setString(1, tripType);
            pstActivities.setString(2, theme);
            pstActivities.setString(3, packageName);
            ResultSet rsActivities = pstActivities.executeQuery();
            if (rsActivities.next()) {
                String activitiesStr = rsActivities.getString("activities");
                String[] activities = activitiesStr.split(",");
                for (int i = 0; i < activities.length; i++) {
                    activities[i] = activities[i].trim();
                }
                addSection(contentPanel, "Activities Included", activities);
            } else {
                addSection(contentPanel, "Activities Included", new String[]{
                        "No activities information available."
                });
            }
            rsActivities.close();
            pstActivities.close();

            
            int pid = -1;
            String pidQuery = "SELECT pid FROM Packages WHERE trip_type = ? AND theme = ? AND destination = ?";
            PreparedStatement pstPid = c.prepareStatement(pidQuery);
            pstPid.setString(1, tripType);
            pstPid.setString(2, theme);
            pstPid.setString(3, packageName);
            ResultSet rsPid = pstPid.executeQuery();
            if (rsPid.next()) {
                pid = rsPid.getInt("pid");
            }
            rsPid.close();
            pstPid.close();

            if (pid != -1) {
                String routeQuery = "SELECT day_number, itinerary_details FROM TravelRoute WHERE pid = ? ORDER BY day_number ASC";
                PreparedStatement pstRoute = c.prepareStatement(routeQuery);
                pstRoute.setInt(1, pid);
                ResultSet rsRoute = pstRoute.executeQuery();
                ArrayList<String> routeDetails = new ArrayList<>();
                while (rsRoute.next()) {
                    int day = rsRoute.getInt("day_number");
                    String detail = rsRoute.getString("itinerary_details");
                    routeDetails.add("Day " + day + ": " + detail);
                }
                rsRoute.close();
                pstRoute.close();

                if (!routeDetails.isEmpty()) {
                    addSection(contentPanel, "Travel Route", routeDetails.toArray(new String[0]));
                } else {
                    addSection(contentPanel, "Travel Route", new String[]{
                            "No itinerary details available for this package."
                    });
                }
            } else {
                addSection(contentPanel, "Travel Route", new String[]{
                        "Package ID not found."
                });
            }

            addSection(contentPanel, "Important Notes", new String[]{
                    "Carry a valid government ID proof.",
                    "Follow local COVID-19 guidelines if applicable.",
                    "Emergency contact: +91 9988776655 (24/7 Helpline)"
            });

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "An error occurred while fetching itinerary details.");
        }

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void addSection(JPanel parent, String title, String[] details) {
        JLabel sectionTitle = new JLabel(title);
        sectionTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        sectionTitle.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        parent.add(sectionTitle);

        JPanel sectionPanel = new JPanel();
        sectionPanel.setLayout(new BoxLayout(sectionPanel, BoxLayout.Y_AXIS));
        sectionPanel.setBackground(new Color(245, 245, 245));
        sectionPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        for (String line : details) {
            JLabel label = new JLabel(line);
            label.setFont(new Font("Tahoma", Font.PLAIN, 14));
            label.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            sectionPanel.add(label);
        }

        parent.add(sectionPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TravelItinerary().setVisible(true);
        });
    }
}

