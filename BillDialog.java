import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.print.PrinterException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.BiConsumer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class BillDialog extends JDialog {

    private static final long serialVersionUID = 1L;

    @SuppressWarnings("this-escape")
    public BillDialog(JFrame owner, List<Vehicle> vehicles, BiConsumer<Vehicle, Integer> onConfirm) {
        super(owner, "Generate Rental Bill", true);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(new Dimension(600, 420));
        setLocationRelativeTo(owner);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(UITheme.BG_LIGHT);
        content.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel header = new JLabel("Generate Rental Bill");
        header.setFont(UITheme.TITLE_FONT);
        header.setForeground(UITheme.PRIMARY_BLUE);
        header.setBorder(new EmptyBorder(6,6,12,6));

        // add header to content
        content.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.CARD_WHITE);
        form.setBorder(new EmptyBorder(12,12,12,12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Name
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(UITheme.LABEL_FONT);
        nameLabel.setForeground(UITheme.TEXT_PRIMARY);
        form.add(nameLabel, gbc);
        JTextField nameField = new JTextField();
        nameField.setFont(UITheme.NORMAL_FONT);
        nameField.setBackground(UITheme.BG_LIGHT);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.8;
        form.add(nameField, gbc);

        // CNIC
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        JLabel cnicLabel = new JLabel("CNIC:");
        cnicLabel.setFont(UITheme.LABEL_FONT);
        cnicLabel.setForeground(UITheme.TEXT_PRIMARY);
        form.add(cnicLabel, gbc);
        JTextField cnicField = new JTextField();
        cnicField.setFont(UITheme.NORMAL_FONT);
        cnicField.setBackground(UITheme.BG_LIGHT);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.8;
        form.add(cnicField, gbc);

        // Address
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.2;
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setFont(UITheme.LABEL_FONT);
        addressLabel.setForeground(UITheme.TEXT_PRIMARY);
        form.add(addressLabel, gbc);
        JTextField addressField = new JTextField();
        addressField.setFont(UITheme.NORMAL_FONT);
        addressField.setBackground(UITheme.BG_LIGHT);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.8;
        form.add(addressField, gbc);

        // Vehicle selector (only available vehicles)
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.2;
        JLabel vehicleLabel = new JLabel("Vehicle:");
        vehicleLabel.setFont(UITheme.LABEL_FONT);
        vehicleLabel.setForeground(UITheme.TEXT_PRIMARY);
        form.add(vehicleLabel, gbc);
        List<Vehicle> available = vehicles.stream().filter(Vehicle::isAvailable).toList();
        JComboBox<Vehicle> vehicleBox = new JComboBox<>(available.toArray(new Vehicle[0]));
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 0.8;
        form.add(vehicleBox, gbc);

        // Days spinner
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.2;
        JLabel daysLabel = new JLabel("Days to Rent:");
        daysLabel.setFont(UITheme.LABEL_FONT);
        daysLabel.setForeground(UITheme.TEXT_PRIMARY);
        form.add(daysLabel, gbc);
        JSpinner daysSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 365, 1));
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 0.8;
        form.add(daysSpinner, gbc);

        // Bill preview
        JLabel previewLabel = new JLabel("Bill Preview:");
        previewLabel.setFont(UITheme.LABEL_FONT);
        previewLabel.setForeground(UITheme.TEXT_PRIMARY);
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.2;
        form.add(previewLabel, gbc);

        JTextArea previewArea = new JTextArea(8, 34);
        previewArea.setFont(UITheme.VALUE_FONT);
        previewArea.setEditable(false);
        previewArea.setBackground(UITheme.BG_LIGHT);
        previewArea.setBorder(new LineBorder(UITheme.BORDER_LIGHT, 1));
        JScrollPane previewScroll = new JScrollPane(previewArea);
        gbc.gridx = 1; gbc.gridy = 5; gbc.weightx = 0.8;
        form.add(previewScroll, gbc);

        // Highlight total label
        JLabel totalLabel = new JLabel("Total: ₹0.00");
        totalLabel.setFont(UITheme.VALUE_FONT);
        totalLabel.setForeground(UITheme.ACCENT_ORANGE);
        gbc.gridx = 1; gbc.gridy = 6; gbc.weightx = 0.8; gbc.anchor = GridBagConstraints.EAST;
        form.add(totalLabel, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(UITheme.CARD_WHITE);
        JButton genBtn = new JButton("Generate Bill");
        JButton confirmBtn = new JButton("Confirm & Rent");
        JButton cancelBtn = new JButton("Cancel");
        JButton printBtn = new JButton("Print");
        JButton saveBtn = new JButton("Save Receipt");

        genBtn.addActionListener((ActionEvent e) -> {
            Vehicle v = (Vehicle) vehicleBox.getSelectedItem();
            int days = (Integer) daysSpinner.getValue();
            if (v == null) {
                JOptionPane.showMessageDialog(this, "No available vehicle selected.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
                double cost = v.calculateRent(days);
                String bill = String.format("Name: %s\nCNIC: %s\nAddress: %s\nVehicle: %s\nDays: %d\nTotal: ₹%.2f",
                    nameField.getText().trim(), cnicField.getText().trim(), addressField.getText().trim(), v.getVehicleNo(), days, cost);
                previewArea.setText(bill);
                totalLabel.setText(String.format("Total: ₹%.2f", cost));
        });

        confirmBtn.addActionListener((ActionEvent e) -> {
            Vehicle v = (Vehicle) vehicleBox.getSelectedItem();
            int days = (Integer) daysSpinner.getValue();
            if (v == null) {
                JOptionPane.showMessageDialog(this, "No available vehicle selected.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                // Mark vehicle rented and notify caller
                onConfirm.accept(v, days);
                dispose();
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelBtn.addActionListener((ActionEvent e) -> dispose());

        printBtn.addActionListener((ActionEvent e) -> {
            try {
                if (previewArea.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Generate the bill first before printing.", "Info", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                previewArea.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Print failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        saveBtn.addActionListener((ActionEvent e) -> {
            if (previewArea.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Generate the bill first before saving.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
            String fname = "rental_receipt_" + LocalDateTime.now().format(fmt) + ".txt";
            try (FileWriter fw = new FileWriter(fname)) {
                fw.write(previewArea.getText());
                JOptionPane.showMessageDialog(this, "Saved receipt to " + fname, "Saved", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Save failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        buttonPanel.add(genBtn);
        buttonPanel.add(printBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(confirmBtn);
        buttonPanel.add(cancelBtn);

        content.add(form, BorderLayout.CENTER);
        content.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(content);
    }
}
