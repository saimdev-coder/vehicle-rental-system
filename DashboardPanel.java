import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class DashboardPanel extends JPanel {

    private static final long serialVersionUID = 1L;
    private final transient List<Vehicle> vehicles;

    @SuppressWarnings("this-escape")
    public DashboardPanel(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
        setLayout(new BorderLayout());
        setBackground(UITheme.BG_LIGHT);
        initializeComponents();
    }

    private void initializeComponents() {
        // Title
        JLabel titleLabel = new JLabel("Dashboard");
        titleLabel.setFont(UITheme.TITLE_FONT);
        titleLabel.setForeground(UITheme.PRIMARY_BLUE);
        titleLabel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(UITheme.CARD_WHITE);
        titlePanel.add(titleLabel, BorderLayout.WEST);

        // Stats Panel
        JPanel statsPanel = createStatsPanel();

        add(titlePanel, BorderLayout.NORTH);
        add(statsPanel, BorderLayout.CENTER);
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setBackground(UITheme.BG_LIGHT);

        int totalVehicles = vehicles.size();
        int availableVehicles = (int) vehicles.stream().filter(Vehicle::isAvailable).count();
        int rentedVehicles = totalVehicles - availableVehicles;
        double totalRevenue = vehicles.stream()
                .filter(v -> !v.isAvailable())
                .mapToDouble(Vehicle::getRentPerDay)
                .sum();

        panel.add(createStatCard("Total Vehicles", String.valueOf(totalVehicles), UITheme.PRIMARY_BLUE));
        panel.add(createStatCard("Available Vehicles", String.valueOf(availableVehicles), UITheme.SUCCESS_GREEN));
        panel.add(createStatCard("Currently Rented", String.valueOf(rentedVehicles), UITheme.ACCENT_ORANGE));
        panel.add(createStatCard("Daily Revenue (₹)", String.format("%.2f", totalRevenue), UITheme.SECONDARY_TEAL));

        return panel;
    }

    private JPanel createStatCard(String label, String value, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(UITheme.CARD_WHITE);
        card.setBorder(new javax.swing.border.CompoundBorder(
                new javax.swing.border.LineBorder(accentColor, 3),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(UITheme.LABEL_FONT);
        labelComp.setForeground(UITheme.TEXT_SECONDARY);

        JLabel valueComp = new JLabel(value);
        valueComp.setFont(UITheme.VALUE_FONT);
        valueComp.setForeground(accentColor);

        card.add(labelComp, BorderLayout.NORTH);
        card.add(valueComp, BorderLayout.CENTER);

        return card;
    }

    public void updateStats() {
        removeAll();
        initializeComponents();
        revalidate();
        repaint();
    }
}
