import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

public class AppFrame extends JFrame implements ActionListener {
    private JButton findRouteButton;
    private JButton clearButton;
    private JFrame frame;
    private JPanel mainPanel;
    private JPanel resultPanel;
    private JComboBox<String> startComboBox;
    private JComboBox<String> endComboBox;
    private JTextArea resultArea;
    private JScrollPane scrollPane;
    private Graph graph;
    private Map<String, Nodes> locationNodes;

    public AppFrame() {
        initializeGraph();
        setupUI();
    }

    private void initializeGraph() {
        graph = new Graph(false); // Changed to undirected graph for bidirectional campus paths
        locationNodes = new HashMap<>();

        Nodes engineeringSchool = new Nodes(0, "Engineering School");
        Nodes csDept = new Nodes(1, "CS Department");
        Nodes lawFaculty = new Nodes(2, "Law Faculty");
        Nodes jqb = new Nodes(3, "JQB");
        Nodes mainGate = new Nodes(4, "Main Gate");
        Nodes performingArts = new Nodes(5, "School of Performing Arts");
        Nodes mathDept = new Nodes(6, "Math Department");
        Nodes balmeLibrary = new Nodes(7, "Balme Library");
        Nodes ugcs = new Nodes(8, "UGCS");
        Nodes businessSchool = new Nodes(9, "Business School");
        Nodes voltaHall = new Nodes(10, "Volta Hall");
        Nodes commonwealth = new Nodes(11, "Commonwealth");
        Nodes greatHall = new Nodes(12, "Great Hall");
        Nodes akuafoHall = new Nodes(13, "Akuafo Hall");
        Nodes legonHall = new Nodes(14, "Legon Hall");
        Nodes bushCanteen = new Nodes(15, "Bush Canteen");
        Nodes sarbahPark = new Nodes(16, "Sarbah Park");
        Nodes fireStation = new Nodes(17, "Fire Station");
        Nodes bankingSquare = new Nodes(18, "Banking Square");
        Nodes nightMarket = new Nodes(19, "Night Market");
        Nodes basicSchool = new Nodes(20, "Basic School");
        Nodes diasporaHalls = new Nodes(21, "Diaspora Halls");

        // Add all nodes to the graph first
        graph.addNode(engineeringSchool, csDept, lawFaculty, jqb, mainGate, performingArts,
                mathDept, balmeLibrary, ugcs, businessSchool, voltaHall, commonwealth,
                greatHall, akuafoHall, legonHall, bushCanteen, sarbahPark, fireStation,
                bankingSquare, nightMarket, basicSchool, diasporaHalls);

        locationNodes.put("Engineering School", engineeringSchool);
        locationNodes.put("CS Department", csDept);
        locationNodes.put("Law Faculty", lawFaculty);
        locationNodes.put("JQB", jqb);
        locationNodes.put("Main Gate", mainGate);
        locationNodes.put("School of Performing Arts", performingArts);
        locationNodes.put("Math Department", mathDept);
        locationNodes.put("Balme Library", balmeLibrary);
        locationNodes.put("UGCS", ugcs);
        locationNodes.put("Business School", businessSchool);
        locationNodes.put("Volta Hall", voltaHall);
        locationNodes.put("Commonwealth", commonwealth);
        locationNodes.put("Great Hall", greatHall);
        locationNodes.put("Akuafo Hall", akuafoHall);
        locationNodes.put("Legon Hall", legonHall);
        locationNodes.put("Bush Canteen", bushCanteen);
        locationNodes.put("Sarbah Park", sarbahPark);
        locationNodes.put("Fire Station", fireStation);
        locationNodes.put("Banking Square", bankingSquare);
        locationNodes.put("Night Market", nightMarket);
        locationNodes.put("Basic School", basicSchool);
        locationNodes.put("Diaspora Halls", diasporaHalls);

        addEdgesToGraph();
    }

    private void addEdgesToGraph() {
        // Core Engineering and CS area connections
        graph.addEdge(locationNodes.get("Engineering School"), locationNodes.get("CS Department"), 270.12);
        graph.addEdge(locationNodes.get("Engineering School"), locationNodes.get("Law Faculty"), 420.88);
        graph.addEdge(locationNodes.get("Engineering School"), locationNodes.get("JQB"), 502.43);
        graph.addEdge(locationNodes.get("CS Department"), locationNodes.get("Law Faculty"), 346.45);
        graph.addEdge(locationNodes.get("CS Department"), locationNodes.get("Math Department"), 208.65);
        graph.addEdge(locationNodes.get("Law Faculty"), locationNodes.get("JQB"), 289.39);
        graph.addEdge(locationNodes.get("JQB"), locationNodes.get("Math Department"), 400.00);

        // Math and UGCS connections
        graph.addEdge(locationNodes.get("Math Department"), locationNodes.get("UGCS"), 653.88);
        graph.addEdge(locationNodes.get("UGCS"), locationNodes.get("Business School"), 407.81);
        graph.addEdge(locationNodes.get("UGCS"), locationNodes.get("Balme Library"), 269.71);

        // Business School and Halls area
        graph.addEdge(locationNodes.get("Business School"), locationNodes.get("Volta Hall"), 346.82);
        graph.addEdge(locationNodes.get("Volta Hall"), locationNodes.get("Commonwealth"), 536.69);
        graph.addEdge(locationNodes.get("Commonwealth"), locationNodes.get("Great Hall"), 586.81);
        graph.addEdge(locationNodes.get("Great Hall"), locationNodes.get("Akuafo Hall"), 300.00);
        graph.addEdge(locationNodes.get("Great Hall"), locationNodes.get("Legon Hall"), 400.00);

        // Main Gate and Performing Arts connections
        graph.addEdge(locationNodes.get("Main Gate"), locationNodes.get("School of Performing Arts"), 50.00);
        graph.addEdge(locationNodes.get("Main Gate"), locationNodes.get("Engineering School"), 800.00);
        graph.addEdge(locationNodes.get("Main Gate"), locationNodes.get("JQB"), 750.00);

        // Performing Arts and Library connections
        graph.addEdge(locationNodes.get("School of Performing Arts"), locationNodes.get("Balme Library"), 992.04);
        graph.addEdge(locationNodes.get("School of Performing Arts"), locationNodes.get("Akuafo Hall"), 701.74);

        // Balme Library connections
        graph.addEdge(locationNodes.get("Balme Library"), locationNodes.get("Akuafo Hall"), 316.59);
        graph.addEdge(locationNodes.get("Balme Library"), locationNodes.get("Commonwealth"), 520.00);
        graph.addEdge(locationNodes.get("Balme Library"), locationNodes.get("Legon Hall"), 586.81);

        // Halls and surrounding areas
        graph.addEdge(locationNodes.get("Legon Hall"), locationNodes.get("Akuafo Hall"), 100.00);
        graph.addEdge(locationNodes.get("Legon Hall"), locationNodes.get("Basic School"), 1015.00);
        graph.addEdge(locationNodes.get("Legon Hall"), locationNodes.get("Sarbah Park"), 500.00);
        graph.addEdge(locationNodes.get("Akuafo Hall"), locationNodes.get("Sarbah Park"), 200.00);

        // Sarbah Park and surrounding areas
        graph.addEdge(locationNodes.get("Sarbah Park"), locationNodes.get("Bush Canteen"), 350.00);
        graph.addEdge(locationNodes.get("Sarbah Park"), locationNodes.get("Basic School"), 800.00);

        // Basic School and Night Market
        graph.addEdge(locationNodes.get("Basic School"), locationNodes.get("Night Market"), 591.36);
        graph.addEdge(locationNodes.get("Diaspora Halls"), locationNodes.get("Basic School"), 800.00);

        // Night Market connections
        graph.addEdge(locationNodes.get("Night Market"), locationNodes.get("Diaspora Halls"), 645.28);
        graph.addEdge(locationNodes.get("Night Market"), locationNodes.get("Banking Square"), 957.14);

        // Bush Canteen and Fire Station
        graph.addEdge(locationNodes.get("Bush Canteen"), locationNodes.get("Fire Station"), 122.85);
        graph.addEdge(locationNodes.get("Banking Square"), locationNodes.get("Bush Canteen"), 600.00);
        graph.addEdge(locationNodes.get("Fire Station"), locationNodes.get("Banking Square"), 957.14);

        // Additional connections for better connectivity
        graph.addEdge(locationNodes.get("Engineering School"), locationNodes.get("Math Department"), 450.00);
        graph.addEdge(locationNodes.get("CS Department"), locationNodes.get("UGCS"), 750.00);
        graph.addEdge(locationNodes.get("Volta Hall"), locationNodes.get("Akuafo Hall"), 400.00);
        graph.addEdge(locationNodes.get("Commonwealth"), locationNodes.get("Legon Hall"), 350.00);
        graph.addEdge(locationNodes.get("Balme Library"), locationNodes.get("Volta Hall"), 600.00);
        graph.addEdge(locationNodes.get("School of Performing Arts"), locationNodes.get("Math Department"), 1200.00);
        graph.addEdge(locationNodes.get("JQB"), locationNodes.get("UGCS"), 550.00);
        graph.addEdge(locationNodes.get("Main Gate"), locationNodes.get("Math Department"), 950.00);
    }

    private void setupUI() {
        frame = new JFrame("UG Navigate - Campus Route Finder");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);

        // Set the frame background color
        frame.getContentPane().setBackground(new Color(240, 244, 248));

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        mainPanel.setBackground(new Color(240, 244, 248));

        // Create header panel
        JPanel headerPanel = createHeaderPanel();

        // Create main content panel with side-by-side layout
        JPanel contentPanel = new JPanel(new BorderLayout(20, 0));
        contentPanel.setBackground(new Color(240, 244, 248));

        JPanel inputPanel = createInputPanel();
        resultPanel = createResultPanel();

        contentPanel.add(inputPanel, BorderLayout.WEST);
        contentPanel.add(resultPanel, BorderLayout.CENTER);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(52, 73, 94));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel titleLabel = new JLabel("CAMPUS MAP");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitleLabel = new JLabel("Advanced Route Optimization & Analysis");
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        subtitleLabel.setForeground(new Color(200, 200, 200));
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(titleLabel, BorderLayout.CENTER);
        panel.add(subtitleLabel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(255, 255, 255));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(52, 152, 219), 3),
                        "Route Configuration",
                        0, 0,
                        new Font("Arial", Font.BOLD, 16),
                        new Color(52, 152, 219)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        panel.setPreferredSize(new Dimension(350, 500));

        String[] locations = { "Select a location", "Engineering School", "CS Department", "Math Department",
                "Law Faculty", "JQB", "Main Gate", "School of Performing Arts", "Balme Library",
                "UGCS", "Business School", "Volta Hall", "Commonwealth", "Great Hall",
                "Akuafo Hall", "Legon Hall", "Bush Canteen", "Sarbah Park", "Fire Station",
                "Banking Square", "Night Market", "Basic School", "Diaspora Halls" };

        // Starting Location Section
        JPanel startSection = createInputSection("Starting Location", locations, 0);
        // Get the combo box from the panel
        for (Component comp : startSection.getComponents()) {
            if (comp instanceof JComboBox) {
                @SuppressWarnings("unchecked")
                JComboBox<String> tempStart = (JComboBox<String>) comp;
                startComboBox = tempStart;
                break;
            }
        }

        // Destination Section
        JPanel destSection = createInputSection("Destination", locations, 0);
        // Get the combo box from the panel
        for (Component comp : destSection.getComponents()) {
            if (comp instanceof JComboBox) {
                @SuppressWarnings("unchecked")
                JComboBox<String> tempEnd = (JComboBox<String>) comp;
                endComboBox = tempEnd;
                break;
            }
        }

        // Accessibility Section (for display purposes)
        JPanel accessibilitySection = createInputSection("Accessibility Type",
                new String[] { "Standard", "Wheelchair", "Elderly", "Visually Impaired", "Mobility Impaired" }, 0);

        // Time Section (for display purposes)
        JPanel timeSection = createInputSection("Departure Time",
                new String[] { "Current Time", "8:00 AM", "9:00 AM", "10:00 AM", "11:00 AM", "12:00 PM",
                        "1:00 PM", "2:00 PM", "3:00 PM", "4:00 PM", "5:00 PM", "6:00 PM" },
                0);

        // Buttons Panel
        JPanel buttonPanel = createButtonPanel();

        // Add all sections to main panel
        panel.add(startSection);
        panel.add(Box.createVerticalStrut(15));
        panel.add(destSection);
        panel.add(Box.createVerticalStrut(15));
        panel.add(accessibilitySection);
        panel.add(Box.createVerticalStrut(15));
        panel.add(timeSection);
        panel.add(Box.createVerticalStrut(25));
        panel.add(buttonPanel);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JPanel createInputSection(String labelText, String[] options, int selectedIndex) {
        JPanel panel = new JPanel(new BorderLayout(10, 5));
        panel.setBackground(new Color(255, 255, 255));

        JLabel label = new JLabel(labelText + ":");
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(new Color(50, 50, 50));

        JComboBox<String> comboBox = new JComboBox<>(options);
        comboBox.setSelectedIndex(selectedIndex);
        comboBox.setPreferredSize(new Dimension(280, 35));
        comboBox.setBackground(new Color(248, 249, 250));
        comboBox.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        comboBox.setFont(new Font("Arial", Font.PLAIN, 12));

        panel.add(label, BorderLayout.NORTH);
        panel.add(comboBox, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 10));
        panel.setBackground(new Color(255, 255, 255));

        findRouteButton = new JButton("🔍 Find Optimal Route");
        findRouteButton.setFont(new Font("Arial", Font.BOLD, 14));
        findRouteButton.setBackground(new Color(52, 152, 219));
        findRouteButton.setForeground(Color.WHITE);
        findRouteButton.setBorder(BorderFactory.createRaisedBevelBorder());
        findRouteButton.setPreferredSize(new Dimension(280, 40));
        findRouteButton.setFocusPainted(false);

        clearButton = new JButton("🗑️ Clear Results");
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.setBackground(new Color(231, 76, 60));
        clearButton.setForeground(Color.WHITE);
        clearButton.setBorder(BorderFactory.createRaisedBevelBorder());
        clearButton.setPreferredSize(new Dimension(280, 40));
        clearButton.setFocusPainted(false);

        panel.add(findRouteButton);
        panel.add(clearButton);

        findRouteButton.addActionListener(this);
        clearButton.addActionListener(this);

        addButtonHoverEffects();

        return panel;
    }

    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(new Color(52, 152, 219), 3),
                        "Route Analysis Results",
                        0, 0,
                        new Font("Arial", Font.BOLD, 16),
                        new Color(52, 152, 219)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        panel.setBackground(new Color(255, 255, 255));

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setBackground(new Color(248, 249, 250));
        resultArea.setForeground(new Color(50, 50, 50));
        resultArea.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        scrollPane = new JScrollPane(resultArea);
        scrollPane.setPreferredSize(new Dimension(550, 500));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == findRouteButton) {
            findRoute();
        } else if (e.getSource() == clearButton) {
            clearResults();
        }
    }

    private void findRoute() {
        try {
            String startLocation = startComboBox.getSelectedItem().toString();
            String endLocation = endComboBox.getSelectedItem().toString();

            if (startLocation.equals("Select a location") || endLocation.equals("Select a location")) {
                JOptionPane.showMessageDialog(frame, "Please select both starting and destination locations.",
                        "Selection Required", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (startLocation.equals(endLocation)) {
                JOptionPane.showMessageDialog(frame, "Starting and destination locations must be different.",
                        "Invalid Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Nodes startNode = locationNodes.get(startLocation);
            Nodes endNode = locationNodes.get(endLocation);

            if (startNode == null || endNode == null) {
                JOptionPane.showMessageDialog(frame, "Invalid location selected.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            RouteOptimizer.RouteAnalysis analysis = RouteOptimizer.findOptimalRoutes(graph, startNode, endNode,
                    new ArrayList<String>());
            displayResults(analysis, startLocation, endLocation);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "An error occurred while finding the route: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void displayResults(RouteOptimizer.RouteAnalysis analysis, String startLocation, String endLocation) {
        StringBuilder result = new StringBuilder();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        String currentTime = sdf.format(new Date());

        result.append("╔══════════════════════════════════════════════════════════════╗\n");
        result.append("║              UG CAMPUS ADVANCED ROUTE ANALYSIS              ║\n");
        result.append("╚══════════════════════════════════════════════════════════════╝\n\n");

        result.append("📍 ROUTE DETAILS:\n");
        result.append("   From: ").append(startLocation).append("\n");
        result.append("   To: ").append(endLocation).append("\n");
        result.append("   Analysis Time: ").append(currentTime).append("\n\n");

        if (analysis.optimalRoute != null) {
            result.append("🎯 OPTIMAL ROUTE:\n");
            result.append("   Algorithm: ").append(analysis.optimalRoute.algorithm).append("\n");
            result.append("   Path: ").append(String.join(" → ", analysis.optimalRoute.path)).append("\n");
            result.append("   Distance: ").append(String.format("%.2f", analysis.optimalRoute.distance))
                    .append(" meters\n");
            result.append("   Base Time: ").append(String.format("%.1f", analysis.optimalRoute.time / 60))
                    .append(" minutes\n\n");
        } else {
            result.append("❌ No route found between the selected locations.\n\n");
        }

        if (!analysis.routes.isEmpty()) {
            result.append("🔄 ALTERNATIVE ROUTES:\n");
            for (int i = 0; i < Math.min(3, analysis.routes.size()); i++) {
                SortingAlgorithms.Route route = analysis.routes.get(i);
                result.append("   ").append(i + 1).append(". ").append(route.algorithm).append(":\n");
                result.append("      Path: ").append(String.join(" → ", route.path)).append("\n");
                result.append("      Distance: ").append(String.format("%.2f", route.distance)).append("m\n");
                result.append("      Time: ").append(String.format("%.1f", route.time)).append("s\n\n");
            }
        }

        result.append("🏛️ CAMPUS LANDMARKS & FACILITIES:\n");
        if (analysis.optimalRoute != null) {
            for (String location : analysis.optimalRoute.path) {
                if (location.contains("Library")) {
                    result.append("   📚 ").append(location).append(" (Study Area)\n");
                } else if (location.contains("Canteen")) {
                    result.append("   🍽️ ").append(location).append(" (Food & Refreshments)\n");
                } else if (location.contains("Park")) {
                    result.append("   🌳 ").append(location).append(" (Recreation Area)\n");
                } else if (location.contains("Bank")) {
                    result.append("   🏦 ").append(location).append(" (Financial Services)\n");
                } else if (location.contains("Market")) {
                    result.append("   🛒 ").append(location).append(" (Shopping Area)\n");
                } else if (location.contains("Station")) {
                    result.append("   🚒 ").append(location).append(" (Emergency Services)\n");
                } else if (location.contains("Hall")) {
                    result.append("   🏠 ").append(location).append(" (Student Accommodation)\n");
                } else if (location.contains("School") || location.contains("Department")) {
                    result.append("   🎓 ").append(location).append(" (Academic Building)\n");
                }
            }
        }

        resultArea.setText(result.toString());
        resultArea.setCaretPosition(0);
    }

    private void clearResults() {
        resultArea.setText("");
        startComboBox.setSelectedIndex(0);
        endComboBox.setSelectedIndex(0);
    }

    private void addButtonHoverEffects() {
        findRouteButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                findRouteButton.setBackground(new Color(41, 128, 185));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                findRouteButton.setBackground(new Color(52, 152, 219));
            }
        });

        clearButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clearButton.setBackground(new Color(192, 57, 43));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                clearButton.setBackground(new Color(231, 76, 60));
            }
        });
    }
}