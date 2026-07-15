import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class RentalsPanel extends JPanel {

    private static final long serialVersionUID = 1L;
    private final transient List<Vehicle> vehicles;
    private final transient Runnable onStateChanged;
    private JTable rentalsTable;
    private DefaultTableModel tableModel;

    @SuppressWarnings("this-escape")
    public RentalsPanel(List<Vehicle> vehicles, Runnable onStateChanged) {
        this.vehicles = vehicles;
        this.onStateChanged = onStateChanged != null ? onStateChanged : () -> {};
        setLayout(new BorderLayout());
        setBackground(UITheme.BG_LIGHT);
        initializeComponents();
    }

    private void initializeComponents() {
        // Title
        JLabel titleLabel = new JLabel("Rentals Management");
        titleLabel.setFont(UITheme.TITLE_FONT);
        titleLabel.setForeground(UITheme.PRIMARY_BLUE);
        titleLabel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(UITheme.CARD_WHITE);
        titlePanel.add(titleLabel, BorderLayout.WEST);

        // Table
        JPanel tablePanel = createTablePanel();

        // Action Buttons
        JPanel buttonPanel = createButtonPanel();

        add(titlePanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.setBackground(UITheme.BG_LIGHT);

        String[] columnNames = {"Vehicle No", "Brand", "Status", "Rent/Day (₹)"};
        tableModel = new DefaultTableModel(columnNames, 0);
        rentalsTable = new JTable(tableModel);
        rentalsTable.setEnabled(false);
        rentalsTable.setFont(UITheme.NORMAL_FONT);
        rentalsTable.setRowHeight(25);
        
        // Style table header
        rentalsTable.getTableHeader().setBackground(UITheme.PRIMARY_BLUE);
        rentalsTable.getTableHeader().setForeground(UITheme.TEXT_LIGHT);
        rentalsTable.getTableHeader().setFont(UITheme.LABEL_FONT);
        
        // Alternate row colors
        rentalsTable.setDefaultRenderer(Object.class, new AlternateRowRenderer());

        updateTableData();

        JScrollPane scrollPane = new JScrollPane(rentalsTable);
        scrollPane.getViewport().setBackground(UITheme.CARD_WHITE);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void updateTableData() {
        tableModel.setRowCount(0);
        for (Vehicle vehicle : vehicles) {
            tableModel.addRow(new Object[]{
                    vehicle.getVehicleNo(),
                    vehicle.getBrand(),
                    vehicle.isAvailable() ? "Available" : "Rented",
                    String.format("%.2f", vehicle.getRentPerDay())
            });
        }
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(new EmptyBorder(15, 10, 15, 10));
        panel.setBackground(UITheme.CARD_WHITE);

        JButton rentBtn = new JButton("🚗 Rent Vehicle");
        JButton returnBtn = new JButton("✓ Return Vehicle");
        JButton refreshBtn = new JButton("🔄 Refresh");

        // Style buttons
        styleButton(rentBtn, UITheme.SECONDARY_TEAL);
        styleButton(returnBtn, UITheme.SUCCESS_GREEN);
        styleButton(refreshBtn, UITheme.PRIMARY_BLUE);

        rentBtn.addActionListener((ActionEvent e) -> showBillDialog());
        returnBtn.addActionListener((ActionEvent e) -> handleReturn());
        refreshBtn.addActionListener((ActionEvent e) -> {
            updateTableData();
            rentalsTable.revalidate();
        });

        panel.add(rentBtn);
        panel.add(returnBtn);
        panel.add(refreshBtn);

        return panel;
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFont(UITheme.BUTTON_FONT);
        button.setBackground(bgColor);
        button.setForeground(UITheme.TEXT_LIGHT);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(8, 15, 8, 15));
    }

    private void showBillDialog() {
        java.awt.Window ownerWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
        JFrame owner = null;
        if (ownerWindow instanceof JFrame ownerFrame) {
            owner = ownerFrame;
        }
        BillDialog dialog = new BillDialog(owner, vehicles, (vehicle, days) -> {
            try {
                vehicle.rentVehicle();
                JOptionPane.showMessageDialog(this, vehicle.getVehicleNo() + " rented successfully.", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                updateTableData();
                onStateChanged.run();
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        dialog.setVisible(true);
    }

    private void handleReturn() {
        String vehicleNo = JOptionPane.showInputDialog(this, "Enter Vehicle Number to Return:");

        if (vehicleNo == null || vehicleNo.isBlank()) {
            return;
        }

        Vehicle selected = findVehicle(vehicleNo.trim());

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Vehicle not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (selected.isAvailable()) {
            JOptionPane.showMessageDialog(this, selected.getVehicleNo() + " is not currently rented.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        selected.returnVehicle();
        JOptionPane.showMessageDialog(this, selected.getVehicleNo() + " returned successfully.", "Success",
                JOptionPane.INFORMATION_MESSAGE);
        updateTableData();
        onStateChanged.run();
    }

    private Vehicle findVehicle(String vehicleNo) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleNo().equalsIgnoreCase(vehicleNo)) {
                return vehicle;
            }
        }
        return null;
    }

    public void refresh() {
        updateTableData();
        rentalsTable.revalidate();
    }
}
