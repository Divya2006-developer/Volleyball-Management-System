import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UpdateProfilePage extends JFrame implements ActionListener {
    private JTextField nameField, emailField, contactField;
    private JPasswordField passwordField, newPasswordField;
    private JButton updateButton, backButton;
    private JFrame parentFrame;

    public UpdateProfilePage(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("Update Profile");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));
        setLocationRelativeTo(null);

       
        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();
        add(nameLabel);
        add(nameField);

        JLabel passwordLabel = new JLabel("Current Password:");
        passwordField = new JPasswordField();
        add(passwordLabel);
        add(passwordField);

        JLabel newPasswordLabel = new JLabel("New Password:");
        newPasswordField = new JPasswordField();
        add(newPasswordLabel);
        add(newPasswordField);

        JLabel emailLabel = new JLabel("Email ID:");
        emailField = new JTextField();
        add(emailLabel);
        add(emailField);

        JLabel contactLabel = new JLabel("Contact Number:");
        contactField = new JTextField();
        add(contactLabel);
        add(contactField);

        // Update Button
        updateButton = new JButton("Update");
        updateButton.addActionListener(this);
        add(updateButton);

       
        backButton = new JButton("Back");
        backButton.addActionListener(this);
        add(backButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == updateButton) {
            String name = nameField.getText();
            String password = new String(passwordField.getPassword());
            String newPassword = new String(newPasswordField.getPassword());
            String email = emailField.getText();
            String contact = contactField.getText();

            if (name.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your name and current password.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                try {
                    
                    String url = "jdbc:mysql://localhost:3306/sportsmanagement";
                    String username = "root";
                    String dbPassword = "Sivanselvi@06";

                   
                    Connection conn = DriverManager.getConnection(url, username, dbPassword);
                    String query = "SELECT * FROM registration WHERE name = ? AND password = ?";
                    PreparedStatement pstmt = conn.prepareStatement(query);
                    pstmt.setString(1, name);
                    pstmt.setString(2, password);
                    ResultSet rs = pstmt.executeQuery();

                    
                    if (rs.next()) {
                        
                        String updateQuery = "UPDATE registration SET name = ?, password = ?, email = ?, contact = ? WHERE name = ?";
                        PreparedStatement updatePstmt = conn.prepareStatement(updateQuery);
                        updatePstmt.setString(1, name);
                        updatePstmt.setString(2, newPassword.isEmpty() ? password : newPassword);
                        updatePstmt.setString(3, email);
                        updatePstmt.setString(4, contact);
                        updatePstmt.setString(5, name);
                        updatePstmt.executeUpdate();

                        updatePstmt.close();
                        JOptionPane.showMessageDialog(this, "Profile updated successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid name or password.", "Error", JOptionPane.ERROR_MESSAGE);
                    }

                    rs.close();
                    pstmt.close();
                    conn.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error updating profile.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (e.getSource() == backButton) {
            parentFrame.setVisible(true);
            dispose();
        }
    }
}
