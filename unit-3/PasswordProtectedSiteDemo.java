import java.awt.*;
import java.net.*;
import javax.swing.*;

public class PasswordProtectedSiteDemo extends JFrame {
    private JTextField urlField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel statusLabel;

    public PasswordProtectedSiteDemo() {
        setTitle("Password Protected Site Login");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel title = new JLabel(
            "Password Protected Site",
            SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Server URL:"), gbc);
        urlField = new JTextField("https://example.com");
        gbc.gridx = 1;
        panel.add(urlField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Username:"), gbc);

        usernameField = new JTextField();
        gbc.gridx = 1;
        panel.add(usernameField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Password:"), gbc);
        passwordField = new JPasswordField();
        gbc.gridx = 1;
        panel.add(passwordField, gbc);
        JButton connectButton = new JButton("Connect");
        gbc.gridx = 1;
        gbc.gridy = 4;
        panel.add(connectButton, gbc);
        statusLabel = new JLabel("Status: Waiting...");
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(statusLabel, gbc);
        add(panel);
        connectButton.addActionListener(e -> authenticate());
    }
    private void authenticate() {
        String username = usernameField.getText();
        char[] password = passwordField.getPassword();
        String urlText = urlField.getText();
        if (username.isEmpty() || password.length == 0) {
            statusLabel.setText("Status: Enter username and password");
            return;
        }
        Authenticator.setDefault(new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });
        try {
            statusLabel.setText("Status: Connecting...");
            URL url = URI.create(urlText).toURL();
            URLConnection connection = url.openConnection();

            connection.connect();
            statusLabel.setText("Status: Connection successful!");
            JOptionPane.showMessageDialog(
                this,
                "Successfully connected!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception ex) {
            statusLabel.setText("Status: Connection failed");
            JOptionPane.showMessageDialog(
                this,
                "Error: " + ex.getMessage(),
                "Authentication Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PasswordProtectedSiteDemo app =new PasswordProtectedSiteDemo();
            app.setVisible(true);
        });
    }
}