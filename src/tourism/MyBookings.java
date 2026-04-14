package tourism;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class MyBookings extends JFrame {

    private String loggedInCustomer;

    public MyBookings(String loggedInCustomer) {
        this.loggedInCustomer = loggedInCustomer;

        setTitle("My Bookings");
        setBounds(300, 120, 900, 500);
        getContentPane().setBackground(new Color(173, 216, 230));
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("My Bookings");
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 10));
        add(heading, BorderLayout.NORTH);

        String[] columns = {"Customer Name", "Package Booked", "Hotel Booked", "Payment Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try {
            Conn c = new Conn();

            int uid = -1;
            String userQuery = "SELECT uid FROM UserLoginHistory WHERE logout_time IS NULL ORDER BY login_time DESC LIMIT 1";
            PreparedStatement pstUser = c.prepareStatement(userQuery);
            ResultSet rsUser = pstUser.executeQuery();
            if (rsUser.next()) {
                uid = rsUser.getInt("uid");
            }
            rsUser.close();
            pstUser.close();

            if (uid == -1) {
                JOptionPane.showMessageDialog(null, "No active user session found.");
                return;
            }

            String bookingQuery = "SELECT customer_name, package_name, hotel_name, payment_status FROM UserBookingView WHERE uid = ?";
            PreparedStatement pstBooking = c.prepareStatement(bookingQuery);
            pstBooking.setInt(1, uid);
            ResultSet rsBooking = pstBooking.executeQuery();

            while (rsBooking.next()) {
                String name = rsBooking.getString("customer_name");
                String packageName = rsBooking.getString("package_name");

                String hotel = rsBooking.getString("hotel_name");
                hotel = (hotel == null || hotel.trim().isEmpty()) ? "Not Booked" : hotel;

                String status = rsBooking.getString("payment_status");
                status = (status == null || status.trim().isEmpty()) ? "Pending" : status;

                model.addRow(new String[]{name, packageName, hotel, status});
            }

            rsBooking.close();
            pstBooking.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        JTable table = new JTable(model) {
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? new Color(245, 245, 245) : Color.WHITE);
                } else {
                    c.setBackground(new Color(220, 240, 255));
                }
                return c;
            }
        };

        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(173, 216, 230));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(173, 216, 230));
        JButton cancelBtn = new JButton("Cancel Booking");
        cancelBtn.setFocusPainted(false);
        cancelBtn.setBackground(new Color(220, 53, 69));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Tahoma", Font.BOLD, 14));
        cancelBtn.setPreferredSize(new Dimension(160, 40));
        buttonPanel.add(cancelBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        cancelBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a booking to cancel.");
                return;
            }

            String selectedPackage = (String) model.getValueAt(selectedRow, 1);
            String paymentStatus = (String) model.getValueAt(selectedRow, 3);

            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this booking?", "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                Conn c = new Conn();

                int uid = -1;
                String userQuery = "SELECT uid FROM UserLoginHistory WHERE logout_time IS NULL ORDER BY login_time DESC LIMIT 1";
                PreparedStatement pstUser = c.prepareStatement(userQuery);
                ResultSet rsUser = pstUser.executeQuery();
                if (rsUser.next()) {
                    uid = rsUser.getInt("uid");
                }
                rsUser.close();
                pstUser.close();

                if (uid == -1) {
                    JOptionPane.showMessageDialog(null, "No active user session found.");
                    return;
                }

                String bidQuery = "SELECT booking_id FROM PackageBookings WHERE uid = ? AND package_name = ? ORDER BY created_at DESC LIMIT 1";
                PreparedStatement pstBid = c.prepareStatement(bidQuery);
                pstBid.setInt(1, uid);
                pstBid.setString(2, selectedPackage);
                ResultSet rsBid = pstBid.executeQuery();

                int bookingId = -1;
                if (rsBid.next()) {
                    bookingId = rsBid.getInt("booking_id");
                }
                rsBid.close();
                pstBid.close();

                if (bookingId == -1) {
                    JOptionPane.showMessageDialog(this, "Could not locate the booking to cancel.");
                    return;
                }

                if (paymentStatus.equalsIgnoreCase("Success")) {
                    String amtQuery = "SELECT paidamt FROM Payments WHERE package_booking_id = ?";
                    PreparedStatement pstAmt = c.prepareStatement(amtQuery);
                    pstAmt.setInt(1, bookingId);
                    ResultSet rsAmt = pstAmt.executeQuery();
                    if (rsAmt.next()) {
                        int amt = rsAmt.getInt("paidamt");
                        JOptionPane.showMessageDialog(this, "Refunding ₹" + amt + " to your account.");
                    } else {
                        JOptionPane.showMessageDialog(this, "Refunding your paid amount to your account.");
                    }
                    rsAmt.close();
                    pstAmt.close();
                }

                PreparedStatement pstDelPayments = c.prepareStatement("DELETE FROM Payments WHERE package_booking_id = ?");
                pstDelPayments.setInt(1, bookingId);
                pstDelPayments.executeUpdate();
                pstDelPayments.close();

                PreparedStatement pstDelHotels = c.prepareStatement("DELETE FROM HotelBooking WHERE booking_id = ?");
                pstDelHotels.setInt(1, bookingId);
                pstDelHotels.executeUpdate();
                pstDelHotels.close();

                PreparedStatement pstDelPackage = c.prepareStatement("DELETE FROM PackageBookings WHERE booking_id = ?");
                pstDelPackage.setInt(1, bookingId);
                pstDelPackage.executeUpdate();
                pstDelPackage.close();

                model.removeRow(selectedRow);
                ImageIcon icon = new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\success.png"); 
            	JOptionPane.showMessageDialog(null, "Booking Cancelled Successfully!", "Cancellation", JOptionPane.PLAIN_MESSAGE, icon);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error occurred while cancelling the booking.");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new MyBookings("Placeholder").setVisible(true);
    }
}
