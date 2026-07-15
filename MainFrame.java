import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class MainFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private final transient List<Vehicle> vehicles = new ArrayList<>();
    private JTabbedPane tabbedPane;
    private transient DashboardPanel dashboardPanel;
    private transient RentalsPanel rentalsPanel;
    private transient AvailableVehiclesPanel availableVehiclesPanel;

    @SuppressWarnings("this-escape")
    public MainFrame() {
        super("Vehicle Rental System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(new Dimension(1200, 800));
        setLocationRelativeTo(null);
        
        createVehicles();
        initializeComponents();
        
        setResizable(true);
        setVisible(true);
    }

    private void createVehicles() {
        vehicles.add(new Car("CAR-101", "Toyota", 4500));
        vehicles.add(new Bike("BIKE-202", "Honda", 1200));
        vehicles.add(new Truck("TRUCK-303", "Mazda", 8500));
    }

    private void initializeComponents() {
        // Header Panel
        JPanel headerPanel = createHeaderPanel();

        // Create Panels
        dashboardPanel = new DashboardPanel(vehicles);
        rentalsPanel = new RentalsPanel(vehicles, this::refreshPanels);
        availableVehiclesPanel = new AvailableVehiclesPanel(vehicles);

        // Tabbed Pane with styling
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBackground(UITheme.BG_LIGHT);
        tabbedPane.setFont(UITheme.LABEL_FONT);
        
        tabbedPane.addTab("📊 Dashboard", dashboardPanel);
        tabbedPane.addTab("🚗 Rentals", rentalsPanel);
        tabbedPane.addTab("🔑 Available Vehicles", availableVehiclesPanel);
        
        // Set tab foreground colors
        tabbedPane.setForegroundAt(0, UITheme.PRIMARY_BLUE);
        tabbedPane.setForegroundAt(1, UITheme.ACCENT_ORANGE);
        tabbedPane.setForegroundAt(2, UITheme.SUCCESS_GREEN);

        // Add components
        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
    }

    private void refreshPanels() {
        dashboardPanel.updateStats();
        rentalsPanel.refresh();
        availableVehiclesPanel.refresh();
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UITheme.PRIMARY_BLUE);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("🏎️ Vehicle Rental Management System");
        titleLabel.setFont(UITheme.TITLE_FONT);
        titleLabel.setForeground(UITheme.TEXT_LIGHT);

        JLabel subtitleLabel = new JLabel("Manage your fleet efficiently");
        subtitleLabel.setFont(UITheme.SUBHEADING_FONT);
        subtitleLabel.setForeground(UITheme.BG_LIGHT);

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(titleLabel, BorderLayout.NORTH);
        textPanel.add(subtitleLabel, BorderLayout.CENTER);

        headerPanel.add(textPanel, BorderLayout.WEST);

        return headerPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}

