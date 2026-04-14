package tourism;
import java.awt.*;
import javax.swing.*;
public class ViewPackage extends JFrame {
    public static void main(String[] args) {
        new ViewPackage().setVisible(true);
    }
    ViewPackage() {
        setTitle("View Packages");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Domestic Packages", createPackagePanel("Domestic"));
        tabbedPane.addTab("International Packages", createPackagePanel("International"));
        add(tabbedPane);
    }
    public JScrollPane createPackagePanel(String packageType) {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        if (packageType.equals("Domestic")) {
            addDomesticPackages(mainPanel);
        } else if (packageType.equals("International")) {
            addInternationalPackages(mainPanel);
        }

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        return scrollPane;
    }

    public void addDomesticPackages(JPanel panel) {
        addThemePackage(panel, "Hill Stations & Nature - General",
                new String[]{"Manali & Shimla", "Ooty & Kodaikanal"},
                new String[] {
                        "Snowy peaks, mall road charm, skiing & scenic drives.<br><font color='blue'><b>Best Visit:</b> December - February</font>",
                        "Lush green hills, tea gardens, lakes and pine forests.<br><font color='blue'><b>Best Visit:</b> March - May</font>"
                },
                new String[] {
                        "6 Days / 5 Nights – Hotel + Cab + Meals + Sightseeing (₹16,000)",
                        "5 Days / 4 Nights – Hotel + Boating + Garden Visit (₹13,000)"
                },
                new String[] {
                        "Skiing, Mall Road, Paragliding, Ropeway, Snowmobile Ride, Apple Orchard Tour",
                        "Boating, Botanical Garden, Trekking, Toy Train, Pine Forest, Tea Estate Tour"
                });

        addThemePackage(panel, "Hill Stations & Nature - Mcleodganj & Dal Lake",
                new String[]{"Mcleodganj", "Dal Lake"},
                new String[] {
                        "Tibetan vibes, serene lakes & mountains.<br><font color='blue'><b>Best Visit:</b> October - December</font>",
                        "Serene lake, houseboats, and scenic beauty.<br><font color='blue'><b>Best Visit:</b> April - June</font>"
                },
                new String[] {
                        "4 Days / 3 Nights – Hotel + Monastery Visit + Trekking (₹9,000)",
                        "3 Days / 2 Nights – Houseboat Stay + Lake Ride (₹11,000)"
                },
                new String[] {
                        "Monasteries, Tibetan Market, Triund Trek",
                        "Shikara Ride, Dal Lake, Mughal Gardens, Floating Market"
                });

        addThemePackage(panel, "Ladakh Adventure",
                new String[]{"Ladakh"},
                new String[]{"Cold desert, mountain passes, monasteries.<br><font color='blue'><b>Best Visit:</b> June - September</font>"},
                new String[]{"6 Days / 5 Nights – Hotel + Jeep Safari + Local Tour (₹19,000)"},
                new String[]{"Pangong Lake, Monasteries, Camel Safari, Magnetic Hill, River Rafting, Stargazing"});

        addThemePackage(panel, "Beach Destinations",
                new String[]{"Goa"},
                new String[]{"Golden beaches, Portuguese vibes, nightlife.<br><font color='blue'><b>Best Visit:</b> November - February</font>"},
                new String[]{"5 Days / 4 Nights – Resort + Breakfast + Water Sports (₹14,000)"},
                new String[]{"Water Sports, Cruise, Beach Party, Dudhsagar Falls, Casino Night, Fort Tour"});

        addThemePackage(panel, "Heritage & Monuments",
                new String[]{"Taj Mahal", "Humayun’s Tomb", "Stone Chariot", "India Gate", "Mysore Palace", "Dashashwamedh Ghat"},
                new String[] {
                        "Eternal symbol of love.<br><font color='blue'><b>Best Visit:</b> November - March</font>",
                        "Mughal architectural gem in Delhi.<br><font color='blue'><b>Best Visit:</b> October - March</font>",
                        "Historic marvel in Karnataka.<br><font color='blue'><b>Best Visit:</b> August - March</font>",
                        "National pride and monument of bravery.<br><font color='blue'><b>Best Visit:</b> October - February</font>",
                        "Grandeur of royal legacy.<br><font color='blue'><b>Best Visit:</b> September - January</font>",
                        "Sacred rituals and riverfront experience.<br><font color='blue'><b>Best Visit:</b> October - March</font>"
                },
                new String[] {
                        "2 Days / 1 Night – Hotel + Entry + Guide + Local Market (₹6,000)",
                        "1 Day Tour – Entry + Taxi + Snacks (₹4,500)",
                        "2 Days / 1 Night – Hotel + Temple Visit + Hotel Stay (₹5,000)",
                        "1 Day Tour – Taxi + Light Show (₹2,000)",
                        "2 Days / 1 Night – Hotel + Palace Entry + Cultural Show + Hotel (₹6,200)",
                        "2 Days / 1 Night – Hotel + Ganga Aarti + Boating + Hotel (₹5,500)"
                },
                new String[] {
                        "Photography, Monument Walk, Mehtab Bagh, Local Cuisine",
                        "Heritage Walk, Lodi Garden, Qawwali Night, Architecture Sketching",
                        "Temple Tour, Ruins Trek, Coracle Ride, Sunset Point",
                        "Sightseeing, Light Show, War Memorial, Street Food",
                        "Light & Sound Show, Gallery Tour, Chamundi Hill, Silk Shopping",
                        "Ganga Aarti, Sunrise Boat Ride, Silk Weaving, Meditation"
                });
    }

    public void addInternationalPackages(JPanel panel) {
        addThemePackage(panel, "Beaches & Island Getaways",
                new String[]{"Bali, Indonesia", "Maldives", "Phuket, Thailand", "Mauritius"},
                new String[] {
                        "Tropical beaches, yoga retreats, water sports, and serene resorts.<br><font color='red'><b>Best Visit:</b> April - October</font>",
                        "Overwater bungalows, crystal-clear waters, and luxurious resorts.<br><font color='red'><b>Best Visit:</b> November - April</font>",
                        "Patong Beach, vibrant nightlife, water sports, and diving.<br><font color='red'><b>Best Visit:</b> November - March</font>",
                        "Coral reefs, lush landscapes, and eco-friendly resorts.<br><font color='red'><b>Best Visit:</b> May - December</font>"
                },
                new String[] {
                        "6 Days / 5 Nights – Hotel + Spa  + Yoga + Water Adventures ($850)",
                        "5 Days / 4 Nights – Hotel + Water Adventures + Snorkeling + Candlelight Dinner ($1,200)",
                        "5 Days / 4 Nights – Hotel + Island Hopping + Nightlife Tour ($700)",
                        "6 Days / 5 Nights – Hotel + Beach + Garden Tour + Water Activities ($950)"
                },
                new String[] {
                        "Surfing, Yoga Retreat, Sunset Cruise, Beach BBQ",
                        "Snorkeling, Scuba Diving, Dolphin Watching, Spa Retreat",
                        "Jet Ski, Snorkeling, Thai Night Market, Island Tours",
                        "Lagoon Snorkeling, Eco Tours, Hiking, Beachside Dining"
                });

        addThemePackage(panel, "Cultural & Heritage",
                new String[]{"Paris, France", "Rome, Italy", "Kyoto, Japan", "Athens, Greece"},
                new String[] {
                        "Eiffel Tower, art galleries, romantic streets, and historical monuments.<br><font color='red'><b>Best Visit:</b> April - June, September - November</font>",
                        "Colosseum, Vatican City, ancient ruins, and Renaissance art.<br><font color='red'><b>Best Visit:</b> March - May</font>",
                        "Temples, Zen gardens, traditional tea ceremonies, and geisha culture.<br><font color='red'><b>Best Visit:</b> March - May, October - November</font>",
                        "Acropolis, Parthenon, ancient ruins, and Mediterranean culture.<br><font color='red'><b>Best Visit:</b> April - October</font>"
                },
                new String[] {
                        "5 Days / 4 Nights – Hotel + Eiffel Visit + Seine Cruise + Museum Tour ($950)",
                        "4 Days / 3 Nights – Hotel + Colosseum + Vatican + Walking Tour ($900)",
                        "5 Days / 4 Nights – Hotel + Temple Walk + Garden Visit + Tea Experience ($850)",
                        "4 Days / 3 Nights – Hotel + Ancient Ruins + Acropolis + Greek Food Tour ($880)"
                },
                new String[] {
                        "Seine River Cruise, Louvre Tour, Romantic Dinner, Montmartre Walk",
                        "Colosseum Tour, Sistine Chapel, Trastevere Walk, Roman Forum",
                        "Zen Garden Meditation, Kimono Wearing, Geisha Show, Gion Walk",
                        "Acropolis Exploration, Greek Cooking Class, History Walk, Island Excursion"
                });

        addThemePackage(panel, "Adventure & Nature",
                new String[]{"Queenstown, New Zealand", "Banff National Park, Canada"},
                new String[] {
                        "Skydiving, bungee jumping, hiking trails, and stunning landscapes.<br><font color='red'><b>Best Visit:</b> December - February</font>",
                        "Mountain lakes, hiking, skiing, wildlife spotting, and stunning mountain ranges.<br><font color='red'><b>Best Visit:</b> June - August</font>"
                },
                new String[] {
                        "6 Days / 5 Nights – Adventure Stay + Guided Tours + Transfers ($1,150)",
                        "5 Days / 4 Nights – Hotel + Wildlife Safari + Lake Tours ($1,000)"
                },
                new String[] {
                        "Bungee Jumping, Skydiving, Gondola Ride, Milford Sound Tour",
                        "Lake Louise Visit, Glacier Walk, Wildlife Safari, Canoeing"
                });
    }

    private int imageIndex = 1;

    public void addThemePackage(JPanel panel, String theme, String[] places, String[] descriptions, String[] offerings, String[] activities) {
        JPanel themePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        themePanel.setBackground(new Color(240, 240, 240));

        JLabel themeLabel = new JLabel(theme);
        themeLabel.setFont(new Font("Arial", Font.BOLD, 26));
        themePanel.add(themeLabel);
        panel.add(themePanel);

        JPanel placesPanel = new JPanel();
        placesPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 20));
        placesPanel.setBackground(Color.WHITE);

        for (int i = 0; i < places.length; i++) {
            JPanel placePanel = createPlacePanel(places[i], descriptions[i], offerings[i], activities[i]);
            placesPanel.add(placePanel);
        }

        panel.add(placesPanel);
    }

    public JPanel createPlacePanel(String place, String description, String offering, String activity) {
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(400, 320));
        String imagePath = "/icons/dest" + imageIndex + ".jpg";
        ImageIcon icon = new ImageIcon(getClass().getResource(imagePath));
        Image img = icon.getImage().getScaledInstance(400, 320, Image.SCALE_SMOOTH);
        JLabel backgroundLabel = new JLabel(new ImageIcon(img));
        backgroundLabel.setBounds(0, 0, 400, 320);
        layeredPane.add(backgroundLabel, Integer.valueOf(0));
        JPanel contentPanel = new JPanel(null);
        contentPanel.setOpaque(false);
        contentPanel.setBounds(0, 0, 400, 320);
        JLabel placeLabel = new JLabel(place);
        placeLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        placeLabel.setForeground(Color.WHITE);
        placeLabel.setBounds(10, 10, 380, 30);
        contentPanel.add(placeLabel);
        JLabel descriptionLabel = new JLabel("<html>" + description + "</html>");
        descriptionLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        descriptionLabel.setForeground(Color.WHITE);
        descriptionLabel.setBounds(10, 45, 380, 80);
        contentPanel.add(descriptionLabel);
        JLabel offeringLabel = new JLabel("<html><b>Package:</b> " + offering + "</html>");
        offeringLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        offeringLabel.setForeground(Color.WHITE);
        offeringLabel.setBounds(10, 130, 380, 40);
        contentPanel.add(offeringLabel);
        JLabel activityLabel = new JLabel("<html><i>Activities:</i> " + activity + "</html>");
        activityLabel.setFont(new Font("Tahoma", Font.ITALIC, 14));
        activityLabel.setForeground(Color.WHITE);
        activityLabel.setBounds(10, 180, 380, 100);
        contentPanel.add(activityLabel);
        layeredPane.add(contentPanel, Integer.valueOf(1));
        JPanel container = new JPanel();
        container.setLayout(new BorderLayout());
        container.setPreferredSize(new Dimension(400, 320));
        container.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        container.add(layeredPane, BorderLayout.CENTER);
        imageIndex++;
        if (imageIndex > 22) imageIndex = 1;
        return container;
    }
}