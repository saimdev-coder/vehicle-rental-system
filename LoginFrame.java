import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox rememberMeCheckBox;
    private final transient Map<String, String> userDatabase;

    @SuppressWarnings("this-escape")
    public LoginFrame() {
        super("Vehicle Rental System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(500, 450));
        setLocationRelativeTo(null);
        setResizable(true);

        userDatabase = initializeUsers();
        initializeComponents();
        setVisible(true);
    }

    private Map<String, String> initializeUsers() {
        Map<String, String> users = new HashMap<>();
        users.put("admin", "admin123");
        users.put("user", "user123");
        users.put("manager", "manager123");
        return users;
    }

    private void initializeComponents() {
        // Header Panel
        JPanel headerPanel = createHeaderPanel();

        // Login Panel
        JPanel loginPanel = createLoginPanel();

        getContentPane().add(headerPanel, BorderLayout.NORTH);
        getContentPane().add(loginPanel, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UITheme.PRIMARY_BLUE);
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("🏎️ Vehicle Rental System");
        titleLabel.setFont(UITheme.TITLE_FONT);
        titleLabel.setForeground(UITheme.TEXT_LIGHT);

        JLabel subtitleLabel = new JLabel("Secure Login");
        subtitleLabel.setFont(UITheme.SUBHEADING_FONT);
        subtitleLabel.setForeground(UITheme.BG_LIGHT);

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(titleLabel, BorderLayout.NORTH);
        textPanel.add(subtitleLabel, BorderLayout.CENTER);

        headerPanel.add(textPanel, BorderLayout.WEST);

        return headerPanel;
    }

    private JPanel createLoginPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UITheme.BG_LIGHT);
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(UITheme.CARD_WHITE);
        formPanel.setBorder(new javax.swing.border.LineBorder(UITheme.BORDER_LIGHT, 2));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username Label
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(UITheme.LABEL_FONT);
        usernameLabel.setForeground(UITheme.TEXT_PRIMARY);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        formPanel.add(usernameLabel, gbc);

        // Username Field
        usernameField = new JTextField(20);
        usernameField.setFont(UITheme.NORMAL_FONT);
        usernameField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1;
        gbc.gridy = 0;
        formPanel.add(usernameField, gbc);

        // Password Label
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(UITheme.LABEL_FONT);
        passwordLabel.setForeground(UITheme.TEXT_PRIMARY);
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(passwordLabel, gbc);

        // Password Field
        passwordField = new JPasswordField(20);
        passwordField.setFont(UITheme.NORMAL_FONT);
        passwordField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(passwordField, gbc);

        // Remember Me Checkbox
        rememberMeCheckBox = new JCheckBox("Remember me");
        rememberMeCheckBox.setFont(UITheme.NORMAL_FONT);
        rememberMeCheckBox.setBackground(UITheme.CARD_WHITE);
        rememberMeCheckBox.setForeground(UITheme.TEXT_PRIMARY);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(rememberMeCheckBox, gbc);

        // Login Button
        JButton loginButton = new JButton("Login");
        loginButton.setFont(UITheme.BUTTON_FONT);
        loginButton.setBackground(UITheme.PRIMARY_BLUE);
        loginButton.setForeground(UITheme.TEXT_LIGHT);
        loginButton.setFocusPainted(true);
        loginButton.setPreferredSize(new Dimension(100, 40));
        loginButton.addActionListener((ActionEvent e) -> handleLogin());

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(loginButton, gbc);

        // Demo Credentials Panel
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(UITheme.BG_LIGHT);
        infoPanel.setBorder(new EmptyBorder(15, 0, 0, 0));

        JLabel infoLabel = new JLabel("<html><b>Demo Credentials:</b><br>Username: admin | Password: admin123<br>Username: user | Password: user123<br>Username: manager | Password: manager123</html>");
        infoLabel.setFont(UITheme.NORMAL_FONT);
        infoLabel.setForeground(UITheme.TEXT_SECONDARY);

        infoPanel.add(infoLabel, BorderLayout.NORTH);

        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(infoPanel, BorderLayout.CENTER);

        return mainPanel;
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password.", "Input Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (userDatabase.containsKey(username) && userDatabase.get(username).equals(password)) {
            JOptionPane.showMessageDialog(this, "Login successful! Welcome, " + username, "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            
            // Close login frame and open main frame
            dispose();
            SwingUtilities.invokeLater(MainFrame::new);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            usernameField.requestFocus();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
