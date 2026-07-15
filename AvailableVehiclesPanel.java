import java.awt.BorderLayout;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class AvailableVehiclesPanel extends JPanel {

    private static final long serialVersionUID = 1L;
    private final transient List<Vehicle> vehicles;
    private JTable availableTable;
    private DefaultTableModel tableModel;

    @SuppressWarnings("this-escape")
    public AvailableVehiclesPanel(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
        setLayout(new BorderLayout());
        setBackground(UITheme.BG_LIGHT);
        initializeComponents();
    }

    private void initializeComponents() {
        // Title
        JLabel titleLabel = new JLabel("Available Vehicles for Rent");
        titleLabel.setFont(UITheme.TITLE_FONT);
        titleLabel.setForeground(UITheme.SUCCESS_GREEN);
        titleLabel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(UITheme.CARD_WHITE);
        titlePanel.add(titleLabel, BorderLayout.WEST);

        // Table
        JPanel tablePanel = createTablePanel();

        add(titlePanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.setBackground(UITheme.BG_LIGHT);

        String[] columnNames = {"Vehicle No", "Brand", "Rent/Day (₹)", "Type"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        availableTable = new JTable(tableModel);
        availableTable.setFont(UITheme.NORMAL_FONT);
        availableTable.setRowHeight(25);
        
        // Style table header
        availableTable.getTableHeader().setBackground(UITheme.SUCCESS_GREEN);
        availableTable.getTableHeader().setForeground(UITheme.TEXT_LIGHT);
        availableTable.getTableHeader().setFont(UITheme.LABEL_FONT);
        
        // Alternate row colors
        availableTable.setDefaultRenderer(Object.class, new AlternateRowRenderer());
        
        updateTableData();

        JScrollPane scrollPane = new JScrollPane(availableTable);
        scrollPane.getViewport().setBackground(UITheme.CARD_WHITE);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void updateTableData() {
        tableModel.setRowCount(0);
        
        List<Vehicle> availableVehicles = vehicles.stream()
                .filter(Vehicle::isAvailable)
                .collect(Collectors.toList());

        if (availableVehicles.isEmpty()) {
            tableModel.addRow(new Object[]{"No vehicles available", "", "", ""});
            return;
        }

        for (Vehicle vehicle : availableVehicles) {
            String type = vehicle.getClass().getSimpleName();
            tableModel.addRow(new Object[]{
                    vehicle.getVehicleNo(),
                    vehicle.getBrand(),
                    String.format("%.2f", vehicle.getRentPerDay()),
                    type
            });
        }
    }

    public void refresh() {
        updateTableData();
        availableTable.revalidate();
        repaint();
    }
}
