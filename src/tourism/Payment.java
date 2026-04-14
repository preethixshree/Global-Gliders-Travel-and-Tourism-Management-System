package tourism;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Payment extends JFrame {

    private JTextField priceField;

    public Payment(int grandTotal) {
        setLayout(null);
        setBounds(300, 120, 1200, 700);
        ImageIcon backgroundIcon = new ImageIcon("C:\\Users\\PREETHI SHREE\\Downloads\\paymentbackground.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(1200, 700, Image.SCALE_SMOOTH);
        JLabel backgroundLabel = new JLabel(new ImageIcon(backgroundImage));
        backgroundLabel.setBounds(0, 0, 1200, 700);
        add(backgroundLabel);

        JLabel titleLabel = new JLabel("Complete Your Payment with GlobalGliders");
        titleLabel.setFont(new Font("Raleway", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(50, 20, 700, 40);
        backgroundLabel.add(titleLabel);

        JLabel priceLabel = new JLabel("Total Amount (₹):");
        priceLabel.setFont(new Font("Raleway", Font.PLAIN, 18));
        priceLabel.setForeground(Color.WHITE);
        priceLabel.setBounds(50, 80, 200, 30);
        backgroundLabel.add(priceLabel);

        priceField = new JTextField();
        String price = Double.toString(grandTotal);
        priceField.setText(price);
        priceField.setFont(new Font("Raleway", Font.PLAIN, 18));
        priceField.setBounds(260, 80, 200, 30);
        backgroundLabel.add(priceField);

        JLabel optionLabel = new JLabel("Select Your Payment Method:");
        optionLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        optionLabel.setForeground(Color.WHITE);
        optionLabel.setBounds(50, 140, 350, 30);
        backgroundLabel.add(optionLabel);

        String[] paymentMethods = { "Paytm", "Google Pay", "PhonePe", "UPI", "Credit/Debit Card" };
        String[] logoPaths = {
            "C:\\Users\\PREETHI SHREE\\Downloads\\paytmi.png",
            "C:\\Users\\PREETHI SHREE\\Downloads\\gpay.jpg",
            "C:\\Users\\PREETHI SHREE\\Downloads\\phonepe.jpg",
            "C:\\Users\\PREETHI SHREE\\Downloads\\upi.jpg",
            "C:\\Users\\PREETHI SHREE\\Downloads\\card.jpg"
        };

        Color darkBlue = new Color(0, 51, 102);
        int yPosition = 190;

        for (int i = 0; i < paymentMethods.length; i++) {
            String method = paymentMethods[i];

            ImageIcon originalIcon = new ImageIcon(logoPaths[i]);
            Image resizedImage = originalIcon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
            ImageIcon resizedIcon = new ImageIcon(resizedImage);

            JButton btn = new JButton("Pay with " + method, resizedIcon);
            btn.setFont(new Font("Raleway", Font.PLAIN, 18));
            btn.setBackground(darkBlue);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setHorizontalTextPosition(SwingConstants.RIGHT);
            btn.setVerticalTextPosition(SwingConstants.CENTER);
            btn.setBounds(50, yPosition, 300, 55);
            addHoverEffect(btn, darkBlue);
            backgroundLabel.add(btn);
            yPosition += 65;

            btn.addActionListener(e -> handlePayment(method));
        }

        JButton cc = new JButton("Currency Converter");
        cc.setFont(new Font("Raleway", Font.PLAIN, 16));
        cc.setBounds(70, yPosition + 20, 250, 40);
        backgroundLabel.add(cc);
        cc.addActionListener(e -> {
            String input = priceField.getText().trim();
            try {
                double foreignAmount = Double.parseDouble(input);
                double conversionRate = 83.2; 
                double inrAmount = foreignAmount * conversionRate;
                priceField.setText(String.format("%.2f", inrAmount));
                JOptionPane.showMessageDialog(this,
                        "Converted to ₹" + String.format("%.2f", inrAmount),
                        "Currency Conversion Successful", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid numeric amount to convert.",
                        "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        });


        JLabel secureNote = new JLabel("Your payment is 100% secure with GlobalGliders.");
        secureNote.setFont(new Font("Raleway", Font.BOLD | Font.ITALIC, 15));
        secureNote.setForeground(new Color(224, 255, 255));
        secureNote.setBounds(50, 570, 500, 25);
        backgroundLabel.add(secureNote);

        setUndecorated(false);
        getContentPane().setBackground(Color.BLACK);
        setVisible(true);
    }

    private void handlePayment(String method) {
        String price = priceField.getText().trim();

        if (price.isEmpty() || !price.matches("\\d+")) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid numeric price.",
                    "Invalid Amount", JOptionPane.ERROR_MESSAGE);
            return;
        }

        switch (method) {
            case "Paytm":
            case "Google Pay":
            case "PhonePe":
                JTextField mobileField = new JTextField();
                mobileField.setPreferredSize(new Dimension(300, 50));
                int mobileOption = JOptionPane.showConfirmDialog(
                        null, mobileField, "Enter your 10-digit mobile number:",
                        JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (mobileOption == JOptionPane.OK_OPTION) {
                    String mobile = mobileField.getText().trim();
                    if (!mobile.matches("\\d{10}")) {
                        if (mobile.length() < 10)
                            showError("Mobile number must be exactly 10 digits. You entered less digits.");
                        else if (mobile.length() > 10)
                            showError("Mobile number must be exactly 10 digits. You entered extra digits.");
                        else
                            showError("Invalid mobile number format.");
                    } else {
                        showSuccess(method, price);
                    }
                }
                break;

            case "UPI":
                JTextField upiField = new JTextField();
                upiField.setPreferredSize(new Dimension(300, 50));
                int upiOption = JOptionPane.showConfirmDialog(
                        null, upiField, "Enter your UPI ID (e.g. user@upi):",
                        JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (upiOption == JOptionPane.OK_OPTION) {
                    String upi = upiField.getText().trim();
                    if (!upi.matches("^[\\w.-]+@[\\w]+$")) {
                        showError("Please enter a valid UPI ID format (example: user@upi).");
                    } else {
                        showSuccess("UPI", price);
                    }
                }
                break;

            case "Credit/Debit Card":
                JPanel cardPanel = new JPanel(new GridLayout(4, 2));
                String[] cardTypes = {"Visa", "MasterCard", "RuPay", "American Express"};
                JComboBox<String> cardType = new JComboBox<>(cardTypes);
                JTextField cardNumber = new JTextField();
                JTextField expiry = new JTextField();
                JTextField cvv = new JPasswordField();

                cardPanel.add(new JLabel("Card Type:"));
                cardPanel.add(cardType);
                cardPanel.add(new JLabel("Card Number (16-digits):"));
                cardPanel.add(cardNumber);
                cardPanel.add(new JLabel("Expiry (MM/YY):"));
                cardPanel.add(expiry);
                cardPanel.add(new JLabel("CVV:"));
                cardPanel.add(cvv);

                JOptionPane optionPane = new JOptionPane(cardPanel,
                        JOptionPane.PLAIN_MESSAGE, JOptionPane.OK_CANCEL_OPTION);
                JDialog dialog = optionPane.createDialog("Enter Card Details");
                dialog.setSize(350, 250);
                dialog.setLocationRelativeTo(this);
                dialog.setVisible(true);

                int result = (int) optionPane.getValue();

                if (result == JOptionPane.OK_OPTION) {
                    String cardNum = cardNumber.getText().trim();
                    String exp = expiry.getText().trim();
                    String cvvText = cvv.getText().trim();

                    if (!cardNum.matches("\\d{16}")) {
                        showError("Card number must be exactly 16 digits.");
                    } else if (!exp.matches("\\d{2}/\\d{2}")) {
                        showError("Expiry must be in MM/YY format.");
                    } else if (!cvvText.matches("\\d{3}")) {
                        showError("CVV must be exactly 3 digits.");
                    } else {
                        showSuccess(cardType.getSelectedItem() + " Card", price);
                    }
                }
                break;
        }
    }
    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
                message,
                "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showSuccess(Object method, String price) {
        
        int uid = -1;
        int packageBookingId = -1;
        int hotelBookingId = -1;

        try {
            Conn c = new Conn();

            // Get current user ID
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

            String packageQuery = "SELECT booking_id FROM PackageBookings WHERE uid = ? ORDER BY created_at DESC LIMIT 1";
            PreparedStatement pstPkg = c.prepareStatement(packageQuery);
            pstPkg.setInt(1, uid);
            ResultSet rsPkg = pstPkg.executeQuery();
            if (rsPkg.next()) {
                packageBookingId = rsPkg.getInt("booking_id");
            }
            rsPkg.close();
            pstPkg.close();

            String hotelQuery = "SELECT hotel_booking_id FROM HotelBooking WHERE uid = ? ORDER BY created_at DESC LIMIT 1";
            PreparedStatement pstHotel = c.prepareStatement(hotelQuery);
            pstHotel.setInt(1, uid);
            ResultSet rsHotel = pstHotel.executeQuery();
            if (rsHotel.next()) {
                hotelBookingId = rsHotel.getInt("hotel_booking_id");
            }
            rsHotel.close();
            pstHotel.close();

            StringBuilder summary = new StringBuilder();
            summary.append("<html><b>Payment Receipt</b><br><br>");
            summary.append("User ID: ").append(uid).append("<br>");
            if (packageBookingId != -1) {
                summary.append("Package Booking ID: ").append(packageBookingId).append("<br>");
            }
            if (hotelBookingId != -1) {
                summary.append("Hotel Booking ID: ").append(hotelBookingId).append("<br>");
            }
            summary.append("Payment Method: ").append(method).append("<br>");
            summary.append("Amount Paid: ₹").append(price).append("<br>");
            summary.append("Status: <font color='green'><b>Success</b></font></html>");

            // Show details
            JOptionPane.showMessageDialog(this, summary.toString(), "Payment Details", JOptionPane.INFORMATION_MESSAGE);
            // Now insert into Payments table
            if (packageBookingId != -1 && hotelBookingId != -1) {
                String insertQuery = "INSERT INTO Payments (uid, package_booking_id, hotel_booking_id, mode, reference_id, status, paidamt) VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pstInsert = c.prepareStatement(insertQuery);
                pstInsert.setInt(1, uid);
                pstInsert.setInt(2, packageBookingId);
                pstInsert.setInt(3, hotelBookingId);
                pstInsert.setString(4, method.toString());
                pstInsert.setString(5, "REF" + System.currentTimeMillis()); 
                pstInsert.setString(6, "Success");
                pstInsert.setInt(7, Integer.parseInt(priceField.getText()));
                pstInsert.executeUpdate();
                pstInsert.close();
            } else {
                JOptionPane.showMessageDialog(null, "Could not find booking records for the user.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }
    private void addHoverEffect(JButton button, Color originalColor) {
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(new Color(30, 75, 140));
            }

            public void mouseExited(MouseEvent evt) {
                button.setBackground(originalColor);
            }
        });
    }

    public static void main(String[] args) {
        new Payment(0);
    }
}
