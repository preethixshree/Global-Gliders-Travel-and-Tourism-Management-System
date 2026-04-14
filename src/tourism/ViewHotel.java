package tourism;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;
public class ViewHotel extends JFrame {
private String[][][] hotels = new String[22][3][4]; 
private String[][] imagePaths = new String[22][3];  
private String[] selectedImages; 
private String[] destinations = {
    "Manali & Shimla", "Ooty & Kodaikanal", "Mcleodganj", "Dal Lake", "Ladakh", "Goa",
    "Taj Mahal", "Humayun’s Tomb", "Stone Chariot", "India Gate", "Mysore Palace", "Dashashwamedh Ghat",
    "Bali, Indonesia", "Maldives", "Phuket, Thailand", "Mauritius", "Paris, France", "Rome, Italy",
    "Kyoto, Japan", "Athens, Greece", "Queenstown, New Zealand", "Banff, Canada"
};
private int currentImageIndex = 0;
private String[] selectedPackageImages;
private String[][] imageCategoryPaths = new String[3][5];  
public ViewHotel() {
    setTitle("View Hotels");
    setSize(1200, 800);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    populateData();
    JTabbedPane mainTabs = new JTabbedPane();
    JPanel domesticPanel = new JPanel(new GridLayout(0, 1, 20, 20));
    JPanel internationalPanel = new JPanel(new GridLayout(0, 1, 20, 20));
    for (int i = 0; i < destinations.length; i++) {
        JPanel destPanel = createDestinationPanel(i);
        if (i < 12)
            domesticPanel.add(destPanel);
        else
            internationalPanel.add(destPanel);
    }
    JScrollPane domScroll = new JScrollPane(domesticPanel);
    JScrollPane intlScroll = new JScrollPane(internationalPanel);
    mainTabs.add("Domestic", domScroll);
    mainTabs.add("International", intlScroll);
    JPanel viewImagePanel = new JPanel(new BorderLayout());
    JPanel buttonPanel = new JPanel();
    JButton goldButton = new JButton("Gold");
    JButton silverButton = new JButton("Silver");
    JButton bronzeButton = new JButton("Bronze");
    buttonPanel.add(goldButton);
    buttonPanel.add(silverButton);
    buttonPanel.add(bronzeButton);
    viewImagePanel.add(buttonPanel, BorderLayout.NORTH);
    JPanel imageGrid = new JPanel(new GridLayout(0, 3, 20, 20));
    JScrollPane scrollPane = new JScrollPane(imageGrid);
    viewImagePanel.add(scrollPane, BorderLayout.CENTER);
    goldButton.addActionListener(e -> showCategoryImages(0, imageGrid));
    silverButton.addActionListener(e -> showCategoryImages(1, imageGrid));
    bronzeButton.addActionListener(e -> showCategoryImages(2, imageGrid));
    mainTabs.add("View Images", viewImagePanel);
    add(mainTabs);
    setVisible(true);
}
private JPanel createDestinationPanel(int index) {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createTitledBorder(destinations[index]));
    JPanel hotelRow = new JPanel(new GridLayout(1, 3, 15, 15));
    for (int j = 0; j < 3; j++) {
        JPanel hotelCard = new JPanel(new BorderLayout());
        hotelCard.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        ImageIcon icon = new ImageIcon(imagePaths[index][j]);
        Image scaledImg = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        JLabel imgLabel = new JLabel(new ImageIcon(scaledImg));
        imgLabel.setHorizontalAlignment(JLabel.CENTER);
        hotelCard.add(imgLabel, BorderLayout.NORTH);
        String[] details = hotels[index][j];
        if (details == null) details = new String[]{"N/A", "N/A", "0.00", "No info available"};
        String price = details[2];
        String currencySymbol = index < 12 ? "₹" : "$";  
        JTextArea txt = new JTextArea(
                "Name: " + details[0] + "\n" +
                "Type: " + details[1] + "\n" +
                "Price: " + currencySymbol + price + "\n" +
                "Offerings: " + details[3]
        );
        txt.setWrapStyleWord(true);
        txt.setLineWrap(true);
        txt.setEditable(false);
        txt.setBackground(hotelCard.getBackground());
        hotelCard.add(txt, BorderLayout.CENTER);
        hotelRow.add(hotelCard);
        hotelCard.add(txt, BorderLayout.CENTER);
        hotelRow.add(hotelCard);
    }
    panel.add(hotelRow, BorderLayout.CENTER);
    return panel;
}
private void populateData() {

	hotels[0][0] = new String[]{"Snow Valley Resorts", "Gold", "3200.00", "Heated Rooms, Buffet Breakfast, Panoramic Mountain View"};
	hotels[0][1] = new String[]{"Hotel Shingar", "Silver", "2500.00", "Room Heater, Travel Desk, Central Location"};
	hotels[0][2] = new String[]{"Hotel Green View", "Bronze", "1800.00", "Basic Rooms, Shared Bonfire Area, Budget Dining"};

	hotels[1][0] = new String[]{"Gem Park Ooty", "Gold", "3000.00", "Lake View Balcony, Spa, Garden Restaurant"};
	hotels[1][1] = new String[]{"Kodai Resort Hotel", "Silver", "2200.00", "Cottage-Style Stay, Lawn Access, Local Cuisine"};
	hotels[1][2] = new String[]{"Hotel Hilltop Towers", "Bronze", "1600.00", "Room Service, Near Bus Stand, Simple Rooms"};

	hotels[2][0] = new String[]{"Hotel Norbu House", "Gold", "2900.00", "Tibetan Décor, Mountain Views, Private Balcony"};
	hotels[2][1] = new String[]{"Hotel Bhagsu", "Silver", "2100.00", "Cafe Inside, Trekking Help Desk, Hot Showers"};
	hotels[2][2] = new String[]{"Pink House Hotel", "Bronze", "1500.00", "Economy Stay, Rooftop Seating, Warm Blankets"};

	hotels[3][0] = new String[]{"Butt’s Clermont Houseboats", "Gold", "3800.00", "Luxury Houseboat, Private Deck, Lake View Dining"};
	hotels[3][1] = new String[]{"Young Bombay Group", "Silver", "2800.00", "Houseboat Stay, Veg Meals, Evening Shikara Ride"};
	hotels[3][2] = new String[]{"Shah Houseboats", "Bronze", "2000.00", "Budget Houseboat, Shared Balcony, Homemade Meals"};

	hotels[4][0] = new String[]{"The Grand Dragon Ladakh", "Gold", "4500.00", "Heated Suites, Terrace Restaurant, Cultural Decor"};
	hotels[4][1] = new String[]{"Hotel Omasila", "Silver", "3000.00", "Valley View Rooms, Garden, Ladakhi Food"};
	hotels[4][2] = new String[]{"Shanti Stupa Inn", "Bronze", "2000.00", "Basic Stay, Hot Water, Quiet Location"};

	hotels[5][0] = new String[]{"The Leela Goa", "Gold", "5500.00", "Private Beach, Infinity Pool, Luxurious Rooms"};
	hotels[5][1] = new String[]{"Taj Exotica Resort", "Silver", "4200.00", "Spacious Villas, Golf Course, Multiple Dining Options"};
	hotels[5][2] = new String[]{"Hotel Palm Grove", "Bronze", "2500.00", "Garden View Rooms, Budget-Friendly, Near Beach"};

	hotels[6][0] = new String[]{"Taj Hotel & Convention Centre", "Gold", "7000.00", "Luxury Rooms, Heritage Restaurant, Near Taj Mahal"};
	hotels[6][1] = new String[]{"Hotel Amar", "Silver", "4200.00", "Near Taj, Pool View, Multi-Cuisine Dining"};
	hotels[6][2] = new String[]{"Hotel Sidhartha", "Bronze", "2500.00", "Budget Stay, View of Taj Mahal, Simple Rooms"};

	hotels[7][0] = new String[]{"The Oberoi", "Gold", "8000.00", "Exclusive Suites, Roof-top Dining, Historical Decor"};
	hotels[7][1] = new String[]{"Basilica Hotel", "Silver", "5400.00", "Luxurious Rooms, Garden Views, Elegant Interiors"};
	hotels[7][2] = new String[]{"Saffron Hotel", "Bronze", "3200.00", "Standard Rooms, Courtyard, Excellent Location"};

	hotels[8][0] = new String[]{"Hampi Heritage Resort", "Gold", "4500.00", "Stone Chariot View, Heritage Rooms, Poolside Dining"};
	hotels[8][1] = new String[]{"Hotel Malligi", "Silver", "3200.00", "Near Stone Chariot, Comfortable Rooms, Multicuisine Restaurant"};
	hotels[8][2] = new String[]{"Hotel Virupaksha", "Bronze", "2000.00", "Basic Rooms, Budget-Friendly, Close to Monuments"};

	hotels[9][0] = new String[]{"The Imperial", "Gold", "6000.00", "Elegant Rooms, Near India Gate, Heritage Style"};
	hotels[9][1] = new String[]{"Park Hotel", "Silver", "4200.00", "Stylish Rooms, Excellent Location, Business Centre"};
	hotels[9][2] = new String[]{"Hotel Connaught", "Bronze", "2800.00", "Simple Rooms, Close to India Gate, Budget-Friendly"};

	hotels[10][0] = new String[]{"Radisson Blu", "Gold", "5500.00", "Palace View Rooms, Indoor Pool, Multicuisine Restaurant"};
	hotels[10][1] = new String[]{"Royal Orchid", "Silver", "4000.00", "Room Service, Heritage Decor, Poolside Dining"};
	hotels[10][2] = new String[]{"Hotel RRR", "Bronze", "2200.00", "Basic Rooms, Central Location, Easy Access to Palace"};

	hotels[11][0] = new String[]{"Hotel Surya", "Gold", "5000.00", "Ganga View Rooms, Roof-top Restaurant, Boating Services"};
	hotels[11][1] = new String[]{"Shivavilas Palace", "Silver", "3500.00", "Cultural Performances, Heritage Rooms, Riverfront Views"};
	hotels[11][2] = new String[]{"Hotel Ganga Kinare", "Bronze", "2200.00", "Budget Rooms, Near Ganga, Simple Dining"};

	hotels[12][0] = new String[]{"The Legian Bali", "Gold", "70.00", "Private Beach Access, Infinity Pool, Oceanfront Fine Dining"};
	hotels[12][1] = new String[]{"Swiss-Belhotel Rainforest", "Silver", "45.00", "Rainforest Views, On-site Spa, Complimentary Breakfast"};
	hotels[12][2] = new String[]{"Champlung Mas Hotel", "Bronze", "30.00", "Rooftop Pool, Free Wi-Fi, Budget-Friendly"};

	hotels[13][0] = new String[]{"Baros Maldives", "Gold", "120.00", "Overwater Villas, Personal Butler, Coral Reef Snorkeling"};
	hotels[13][1] = new String[]{"Arena Beach Hotel", "Silver", "75.00", "Ocean View Rooms, Water Sports Desk, Restaurant"};
	hotels[13][2] = new String[]{"UI Inn Hulhumale", "Bronze", "45.00", "Basic Rooms, Proximity to Beach, Airport Shuttle"};

	hotels[14][0] = new String[]{"The Shore at Katathani", "Gold", "85.00", "Private Pools, Adults-Only Villas, Ocean Panorama"};
	hotels[14][1] = new String[]{"The Bloc Hotel Patong", "Silver", "50.00", "Rooftop Bar, Walk to Patong Beach, Modern Interiors"};
	hotels[14][2] = new String[]{"Lub d Phuket Patong", "Bronze", "30.00", "Shared Spaces, Youth-Friendly, Budget Dorms"};

	hotels[15][0] = new String[]{"LUX* Belle Mare", "Gold", "110.00", "Luxury Villas, Personal Concierge, Premium Dining"};
	hotels[15][1] = new String[]{"Veranda Palmar Beach Hotel", "Silver", "60.00", "All-Inclusive Meals, Water Activities, Beach Loungers"};
	hotels[15][2] = new String[]{"Le Bamboo Guest House", "Bronze", "35.00", "Simple Rooms, Local Cuisine, Garden View"};

	hotels[16][0] = new String[]{"Shangri-La Paris", "Gold", "130.00", "Eiffel Tower Suites, Michelin-Star Dining, Chauffeur Service"};
	hotels[16][1] = new String[]{"Hotel Le Six", "Silver", "75.00", "Boutique Interiors, Spa Access, Central Location"};
	hotels[16][2] = new String[]{"Hotel Eiffel Kensington", "Bronze", "40.00", "Cozy Rooms, 5-min Walk to Eiffel Tower, Budget Amenities"};

	hotels[17][0] = new String[]{"Hotel Eden Rome", "Gold", "120.00", "Rooftop Terrace, Designer Suites, Roman Spa"};
	hotels[17][1] = new String[]{"Hotel Quirinale", "Silver", "65.00", "Classic Rooms, Near Opera House, Buffet Breakfast"};
	hotels[17][2] = new String[]{"Hotel Marsala", "Bronze", "35.00", "Basic Lodging, Proximity to Termini Station, Budget Price"};

	hotels[18][0] = new String[]{"Hotel The Celestine Kyoto Gion", "Gold", "100.00", "Traditional Ryokan Feel, Public Baths, Luxury Suites"};
	hotels[18][1] = new String[]{"Hotel Gracery Kyoto", "Silver", "60.00", "Smart Rooms, City Center Access, Modern Facilities"};
	hotels[18][2] = new String[]{"Piece Hostel Kyoto", "Bronze", "35.00", "Self-Serve Kitchen, Minimalist Design, Social Lounge"};

	hotels[19][0] = new String[]{"Hotel Grande Bretagne", "Gold", "95.00", "Acropolis Rooftop Dining, Spa, Historical Elegance"};
	hotels[19][1] = new String[]{"Airotel Parthenon", "Silver", "55.00", "Acropolis Proximity, Local Cuisine, Breakfast Included"};
	hotels[19][2] = new String[]{"Hotel Pythagorion", "Bronze", "35.00", "Clean Rooms, Value Stay, Walkable Location"};

	hotels[20][0] = new String[]{"Eichardt's Private Hotel", "Gold", "120.00", "Lakefront Suites, Gourmet Breakfast, Fireplaces"};
	hotels[20][1] = new String[]{"Copthorne Hotel & Resort", "Silver", "70.00", "Mountain View, Outdoor Spa, In-house Dining"};
	hotels[20][2] = new String[]{"Reavers Lodge", "Bronze", "35.00", "Shared Kitchen, Tour Desk, Backpacker Friendly"};

	hotels[21][0] = new String[]{"Fairmont Banff Springs", "Gold", "130.00", "Heritage Castle Design, Luxury Spa, Mountain Scenery"};
	hotels[21][1] = new String[]{"Banff Ptarmigan Inn", "Silver", "75.00", "Heated Pool, Alpine Decor, Free Parking"};
	hotels[21][2] = new String[]{"Samesun Banff Hostel", "Bronze", "40.00", "Bunk Rooms, Community Events, Mountain Views"};

	
    imageCategoryPaths[0] = new String[]{
            "C:\\Users\\PREETHI SHREE\\Downloads\\gold1.jpg", "C:\\Users\\PREETHI SHREE\\Downloads\\gold2.jpg", 
            "C:\\Users\\PREETHI SHREE\\Downloads\\gold3.jpg", "C:\\Users\\PREETHI SHREE\\Downloads\\gold4.jpg", "C:\\Users\\PREETHI SHREE\\Downloads\\gold5.jpg"
    };

    imageCategoryPaths[1] = new String[]{
            "C:\\Users\\PREETHI SHREE\\Downloads\\silver1.jpg", "C:\\Users\\PREETHI SHREE\\Downloads\\silver2.jpg", "C:\\Users\\PREETHI SHREE\\Downloads\\silver3.jpg",
            "C:\\Users\\PREETHI SHREE\\Downloads\\silver4.jpg", "C:\\Users\\PREETHI SHREE\\Downloads\\silver5.jpg"
    };

    imageCategoryPaths[2] = new String[]{
            "C:\\Users\\PREETHI SHREE\\Downloads\\bronze1.jpg", "C:\\Users\\PREETHI SHREE\\Downloads\\bronze2.jpg", "C:\\Users\\PREETHI SHREE\\Downloads\\bronze3.jpg",
            "C:\\Users\\PREETHI SHREE\\Downloads\\bronze4.jpg", "C:\\Users\\PREETHI SHREE\\Downloads\\bronze5.jpg"
    };
}
private void showCategoryImages(int categoryIndex, JPanel panel) {
    panel.removeAll(); 
    String[] paths = imageCategoryPaths[categoryIndex];
    String categoryName = switch (categoryIndex) {
        case 0 -> "GOLD";
        case 1 -> "SILVER";
        default -> "BRONZE";
    };
    String[] captions = switch (categoryName) {
        case "GOLD" -> new String[]{
            "Bedroom with Balcony",
            "Bathroom with Bathtub",
            "Dining Lounge",
            "Large Swimming Pool Area",
            "Premium Spa"
        };
        case "SILVER" -> new String[] {
            "Classic Bedroom with Outside View",
            "Bathroom with Showers",
            "Dining Area",
            "Small Swimming Pool Area",
            "Includes"
        };
        case "BRONZE" -> new String[]{
            "Budget Bedroom",
            "Bathroom",
            "Dining Table",
            "Single Swimming Pool",
            "Included TV, Free WiFi"
        };
        default -> new String[]{"Feature 1", "Feature 2", "Feature 3", "Feature 4", "Feature 5"};
    };
    panel.setLayout(new GridLayout(2, 3, 20, 20)); 
    for (int i = 0; i < 5; i++) {
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setPreferredSize(new Dimension(300, 400));
        box.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        try {
            ImageIcon icon = new ImageIcon(paths[i]);
            Image scaledImg = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            JLabel imgLabel = new JLabel(new ImageIcon(scaledImg));
            imgLabel.setAlignmentX(Component.CENTER_ALIGNMENT); 

            String captionText = "<html><center><b>" + categoryName.charAt(0) + categoryName.substring(1).toLowerCase() + "</b><br>" + captions[i] + "</center></html>";
            JLabel caption = new JLabel(captionText, JLabel.CENTER);
            caption.setFont(new Font("Arial", Font.PLAIN, 12));
            caption.setAlignmentX(Component.CENTER_ALIGNMENT); 
            caption.setMaximumSize(new Dimension(300, 60)); 
            box.add(imgLabel);
            box.add(Box.createRigidArea(new Dimension(0, 5))); 
            box.add(caption);
        } catch (Exception e) {
            JLabel errorLabel = new JLabel("Image not found", JLabel.CENTER);
            errorLabel.setForeground(Color.RED);
            box.add(errorLabel);
        }
        panel.add(box);
    }
    panel.revalidate();
    panel.repaint();
}
public static void main(String[] args) {
    new ViewHotel().setVisible(true);
}
}
