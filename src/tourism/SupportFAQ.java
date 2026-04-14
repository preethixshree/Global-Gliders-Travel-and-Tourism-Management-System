package tourism;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SupportFAQ extends JFrame {

    public SupportFAQ() {
        setTitle("FAQ & FeedBack");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        
        JLabel header = new JLabel("FAQ & FEEDBACK", SwingConstants.CENTER);
        header.setFont(new Font("Tahoma", Font.BOLD, 26));
        header.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        mainPanel.add(header, BorderLayout.NORTH);

        
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        addTestimonials(contentPanel);
        addFAQSection(contentPanel);
        addFeedbackForm(contentPanel);

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void addTestimonials(JPanel parent) {
        JLabel title = new JLabel("What Our Travelers Say", SwingConstants.CENTER); 
        title.setFont(new Font("Tahoma", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0)); 
        title.setAlignmentX(Component.CENTER_ALIGNMENT);  
        parent.add(title);

        JPanel testimonialPanel = new JPanel(new GridLayout(0, 2, 20, 20));
        testimonialPanel.setBackground(Color.WHITE);

        String[] names = {"Ramesh", "Sam", "Singh", "Abirami"};
        String[] feedbacks = {
                "The trip to Manali was amazing. Great hotel and service!",
                "Customer support was quick and very helpful during our trip to Bali.",
                "Loved the itinerary and coordination. Will book again!",
                "The cultural tour in Rajasthan was very well organized. Highly recommend!"
        };

        for (int i = 0; i < names.length; i++) {
            testimonialPanel.add(createTestimonialCard(names[i], feedbacks[i]));
        }
        parent.add(testimonialPanel);
    }

    private JPanel createTestimonialCard(String name, String feedback) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setPreferredSize(new Dimension(450, 100));

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("Tahoma", Font.BOLD, 14));

        JTextArea feedbackText = new JTextArea(feedback);
        feedbackText.setWrapStyleWord(true);
        feedbackText.setLineWrap(true);
        feedbackText.setEditable(false);
        feedbackText.setFocusable(false);
        feedbackText.setBackground(new Color(245, 245, 245));
        feedbackText.setFont(new Font("Tahoma", Font.PLAIN, 12));

        card.add(nameLabel, BorderLayout.NORTH);
        card.add(feedbackText, BorderLayout.CENTER);

        return card;
    }

    private void addFAQSection(JPanel parent) {
        JLabel faqTitle = new JLabel("Frequently Asked Questions", SwingConstants.CENTER); 
        faqTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        faqTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0)); 
        faqTitle.setAlignmentX(Component.CENTER_ALIGNMENT); 
        parent.add(faqTitle);

        String[][] faqs = {
                {"How do I book a package?", "Go to the View Packages section, select your package and click 'Book Now'."},
                {"Can I customize my itinerary?", "Yes, you can connect with our support team for customizations."},
                {"What payment options are available?", "We support UPI, Paytm, Google Pay, PhonePe, and Credit/Debit Cards."},
                {"Is customer support available 24/7?", "Yes, our support team is available round-the-clock during your trip."}
        };

        for (String[] faq : faqs) {
            parent.add(createFAQItem(faq[0], faq[1]));
        }
    }

    private JPanel createFAQItem(String question, String answer) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel qLabel = new JLabel("<html><b>Q: " + question + "</b></html>");
        qLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));

        JTextArea aLabel = new JTextArea("A: " + answer);
        aLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
        aLabel.setLineWrap(true);
        aLabel.setWrapStyleWord(true);
        aLabel.setEditable(false);
        aLabel.setOpaque(false);
        aLabel.setBorder(null);

        panel.add(qLabel, BorderLayout.NORTH);
        panel.add(aLabel, BorderLayout.CENTER);

        return panel;
    }

    private void addFeedbackForm(JPanel parent) {
        JLabel feedbackTitle = new JLabel("Share Your Experience", SwingConstants.CENTER); 
        feedbackTitle.setFont(new Font("Tahoma", Font.BOLD, 20));
        feedbackTitle.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0)); 
        feedbackTitle.setAlignmentX(Component.CENTER_ALIGNMENT); 
        parent.add(feedbackTitle);

        JTextArea feedbackArea = new JTextArea(5, 40);
        feedbackArea.setFont(new Font("Tahoma", Font.PLAIN, 13));
        feedbackArea.setLineWrap(true);
        feedbackArea.setWrapStyleWord(true);
        feedbackArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JScrollPane feedbackScroll = new JScrollPane(feedbackArea);
        feedbackScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        parent.add(feedbackScroll);

        JButton submitBtn = new JButton("Submit Feedback");
        submitBtn.setBackground(new Color(0, 123, 255));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.setPreferredSize(new Dimension(150, 30));

         

        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	int currentUserUid = -1;
                try {
                    Conn c = new Conn();

                    
                    String userQuery = "SELECT uid FROM UserLoginHistory WHERE logout_time IS NULL ORDER BY login_time DESC LIMIT 1";
                    PreparedStatement pstUser = c.prepareStatement(userQuery);
                    ResultSet rsUser = pstUser.executeQuery();
                    if (rsUser.next()) {
                        currentUserUid = rsUser.getInt("uid");
                    } 
                    rsUser.close();
                    pstUser.close();

                    if (currentUserUid == -1) {
                        JOptionPane.showMessageDialog(null, "No active user session found.");
                        return;
                    }

                    if (hasCompletedBooking(currentUserUid)) {
                        String feedback = feedbackArea.getText().trim();
                        if (!feedback.isEmpty()) {
                            // Submit feedback to the database
                            submitFeedback(currentUserUid, feedback);
                            JOptionPane.showMessageDialog(null, "Thank you for your feedback!", "Submitted", JOptionPane.INFORMATION_MESSAGE);
                            feedbackArea.setText("");
                        } else {
                            JOptionPane.showMessageDialog(null, "Please enter feedback before submitting.", "Warning", JOptionPane.WARNING_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "You need to complete a booking to provide feedback.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });

        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(submitBtn);
        parent.add(buttonPanel);
    }
    private boolean hasCompletedBooking(int uid) {
        try {
            Conn c = new Conn();
            String query = "SELECT p.payment_id " +
                           "FROM Payments p " +
                           "JOIN PackageBookings pb ON p.package_booking_id = pb.booking_id " +
                           "JOIN HotelBooking hb ON p.hotel_booking_id = hb.hotel_booking_id " +
                           "WHERE p.uid = ? AND p.status = 'Success' " +
                           "AND pb.uid = ? AND hb.uid = ? " +
                           "ORDER BY p.paid_on DESC LIMIT 1";

            PreparedStatement stmt = c.prepareStatement(query);
            stmt.setInt(1, uid);
            stmt.setInt(2, uid);
            stmt.setInt(3, uid);

            ResultSet rs = stmt.executeQuery();
            boolean result = rs.next();  
            rs.close();
            stmt.close();
            return result;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    private void submitFeedback(int uid, String feedback) {
        try {
            Conn c = new Conn();
            String insertFeedbackQuery = "INSERT INTO Feedback (uid, comments) VALUES (?, ?)";
            PreparedStatement stmt = c.prepareStatement(insertFeedbackQuery);
            stmt.setInt(1, uid);
            stmt.setString(2, feedback);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SupportFAQ().setVisible(true);
        });
    }
}
