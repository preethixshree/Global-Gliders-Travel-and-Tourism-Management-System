package tourism;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

public class BookInvoice extends JFrame {
    private String customerName;
    private String tripType;
    private String packageName;
    private String bookingId;
    private int price;
    private String hotelBookingId = "-";
    private String hotelName = "-";
    private int uid;

    public BookInvoice() {
        fetchLatestBookingDetails();

        setTitle("Booking Invoice");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("Booking Information", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(heading, BorderLayout.NORTH);

        JTextArea invoiceText = new JTextArea();
        invoiceText.setEditable(false);
        invoiceText.setFont(new Font("Monospaced", Font.PLAIN, 14));
        invoiceText.setText(
                "Customer Name: " + customerName + "\n" +
                "Trip Type: " + tripType + "\n" +
                "Package: " + packageName + "\n" +
                "Booking ID: " + bookingId + "\n" +
                "Hotel Booking ID: " + hotelBookingId + "\n" +
                "Hotel Name: " + hotelName + "\n" +
                "Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) + "\n" +
                "Total Amount Paid: ₹" + price + "\n"
        );
        add(new JScrollPane(invoiceText), BorderLayout.CENTER);

        JButton downloadButton = new JButton("Download PDF Invoice");
        downloadButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        downloadButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generatePDF();
            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        bottomPanel.add(downloadButton);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void fetchLatestBookingDetails() {
        try {
            Conn c = new Conn();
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

            String bookingQuery = "SELECT * FROM PackageBookings pb JOIN GGUser u ON pb.uid = u.uid WHERE pb.uid = ? ORDER BY pb.created_at DESC LIMIT 1";
            PreparedStatement pstBooking = c.prepareStatement(bookingQuery);
            pstBooking.setInt(1, uid);
            ResultSet rsBooking = pstBooking.executeQuery();
            if (rsBooking.next()) {
                bookingId = String.valueOf(rsBooking.getInt("booking_id"));
                packageName = rsBooking.getString("package_name");
                tripType = rsBooking.getString("trip_type");
                customerName = rsBooking.getString("full_name");
            }
            rsBooking.close();
            pstBooking.close();

            String hotelQuery = "SELECT * FROM HotelBooking WHERE uid = ? AND booking_id = ? LIMIT 1";
            PreparedStatement pstHotel = c.prepareStatement(hotelQuery);
            pstHotel.setInt(1, uid);
            pstHotel.setInt(2, Integer.parseInt(bookingId));
            ResultSet rsHotel = pstHotel.executeQuery();
            if (rsHotel.next()) {
                hotelBookingId = String.valueOf(rsHotel.getInt("hotel_booking_id"));
                hotelName = rsHotel.getString("hotel_name");
            }
            rsHotel.close();
            pstHotel.close();

            String paymentQuery = "SELECT paidamt FROM Payments WHERE uid = ? AND package_booking_id = ? LIMIT 1";
            PreparedStatement pstPay = c.prepareStatement(paymentQuery);
            pstPay.setInt(1, uid);
            pstPay.setInt(2, Integer.parseInt(bookingId));
            ResultSet rsPay = pstPay.executeQuery();
            if (rsPay.next()) {
                price = rsPay.getInt("paidamt");
            }
            rsPay.close();
            pstPay.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
    }

    private void generatePDF() {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);

        try {
            File fontFile = new File("src/icons/Roboto-Regular.ttf");
            PDType0Font robotoFont = PDType0Font.load(document, fontFile);

            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            contentStream.beginText();
            contentStream.setFont(robotoFont, 20);
            contentStream.setLeading(25f);
            contentStream.newLineAtOffset(70, 750);
            contentStream.showText("Global Gliders - Booking Invoice");
            contentStream.newLine();

            contentStream.setFont(robotoFont, 14);
            contentStream.newLine();
            contentStream.showText("Customer Name: " + customerName);
            contentStream.newLine();
            contentStream.showText("Trip Type: " + tripType);
            contentStream.newLine();
            contentStream.showText("Package Booking ID: " + bookingId);
            contentStream.newLine();
            contentStream.showText("Package Booked Name: " + packageName);
            contentStream.newLine();
            contentStream.showText("Hotel Booking ID: " + hotelBookingId);
            contentStream.newLine();
            contentStream.showText("Hotel Booked Name: " + hotelName);
            contentStream.newLine();
            contentStream.showText("Total Amount Paid: ₹" + price);
            contentStream.newLine();
            contentStream.showText("Date of Pdf Generated: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            contentStream.newLine();
            contentStream.newLine();
            contentStream.setFont(robotoFont, 12);
            contentStream.showText("Thank you for booking with us!");
            contentStream.endText();

            contentStream.close();

            String outputPath = "BookingInvoice_" + bookingId + ".pdf";
            document.save(outputPath);

            JOptionPane.showMessageDialog(this, "PDF Invoice saved as: " + outputPath);
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to generate PDF invoice.");
        } finally {
            try {
                document.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new BookInvoice();
    }
}