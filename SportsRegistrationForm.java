import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class SportsRegistrationForm extends JFrame implements ActionListener {
    private JTextField nameField, ageField, contactField, emailField;
    private JPasswordField passwordField;
    private JComboBox<String> genderComboBox, roleComboBox;
    private JButton submitButton, clearButton, backButton;
    private JTextArea outputArea;
    private JFrame parentFrame;

    private static int playerIdCounter = 100;  
    private static int coachIdCounter = 200;   

    public SportsRegistrationForm(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("Sports Management Registration Form");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.LIGHT_GRAY);
        
        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        formPanel.setBackground(Color.LIGHT_GRAY);

        JLabel nameLabel = new JLabel("Name *  :");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(nameLabel);
        nameField = new JTextField();
        formPanel.add(nameField);

        JLabel ageLabel = new JLabel("Age *  :");
        ageLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(ageLabel);
        ageField = new JTextField();
        formPanel.add(ageField);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(genderLabel);
        genderComboBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        formPanel.add(genderComboBox);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(roleLabel);
        roleComboBox = new JComboBox<>(new String[]{"Coach", "Player"});
        formPanel.add(roleComboBox);

        JLabel passwordLabel = new JLabel("Create Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(passwordLabel);
        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        JLabel contactLabel = new JLabel("Contact Number:");
        contactLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(contactLabel);
        contactField = new JTextField();
        formPanel.add(contactField);

        JLabel emailLabel = new JLabel("Email ID *  :");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(emailLabel);
        emailField = new JTextField();
        formPanel.add(emailField);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.LIGHT_GRAY);
        submitButton = new JButton("Submit");
        submitButton.setBackground(Color.WHITE);
        submitButton.setForeground(Color.BLUE);
        submitButton.addActionListener(this);
        clearButton = new JButton("Clear");
        clearButton.setBackground(Color.WHITE);
        clearButton.setForeground(Color.BLUE);
        clearButton.addActionListener(this);
        backButton = new JButton("Back");
        backButton.setBackground(Color.WHITE);
        backButton.setForeground(Color.BLUE);
        backButton.addActionListener(this);
        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        outputArea = new JTextArea(5, 20);
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createTitledBorder("Registration Details"));
        outputArea.setBackground(Color.WHITE);
        outputArea.setForeground(Color.BLACK);
        add(new JScrollPane(outputArea), BorderLayout.NORTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String name = nameField.getText();
            String age = ageField.getText();
            String gender = (String) genderComboBox.getSelectedItem();
            String role = (String) roleComboBox.getSelectedItem();
            String passwordd = new String(passwordField.getPassword());
            String contact = contactField.getText();
            String email = emailField.getText();

            if (name.isEmpty() || age.isEmpty() || contact.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (contact.length() > 10) {
                JOptionPane.showMessageDialog(this, "Contact number should not exceed 10 digits.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!isValidPassword(passwordd)) {
                JOptionPane.showMessageDialog(this, "Password must be at least 8 characters long and contain at least one uppercase letter, one lowercase letter, and one number.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                String registrationDetails = "Name: " + name +
                                             "\nAge: " + age +
                                             "\nGender: " + gender +
                                             "\nRole: " + role +
                                             "\nPassword: " + passwordd +
                                             "\nContact Number: " + contact +
                                             "\nEmail ID: " + email;

                int generatedId = 0;
                if (role.equals("Player")) {
                    generatedId = generatePlayerId();
                    registrationDetails += "\nPlayer ID: " + generatedId;
                } else if (role.equals("Coach")) {
                    generatedId = generateCoachId();
                    registrationDetails += "\nCoach ID: " + generatedId;
                }

                registrationDetails += "\n\n";
                outputArea.setText(registrationDetails);

                try {
                    String url = "jdbc:mysql://localhost:3306/sportsmanagement";
                    String dbUsername = "root";
                    String dbPassword = "Sivanselvi@06";

                    Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
                    String query = "INSERT INTO registration (name, age, gender, role, password, contact, email) VALUES (?, ?, ?, ?, ?, ?, ?)";
                    PreparedStatement pstmt = conn.prepareStatement(query);
                    pstmt.setString(1, name);
                    pstmt.setString(2, age);
                    pstmt.setString(3, gender);
                    pstmt.setString(4, role);
                    pstmt.setString(5, passwordd);
                    pstmt.setString(6, contact);
                    pstmt.setString(7, email);
                    pstmt.executeUpdate();

                    pstmt.close();
                    conn.close();
                    JOptionPane.showMessageDialog(this, "Registration Successful!\nYour ID: " + generatedId);
                    
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error during registration.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (e.getSource() == clearButton) {
            nameField.setText("");
            ageField.setText("");
            genderComboBox.setSelectedIndex(0);
            roleComboBox.setSelectedIndex(0);
            passwordField.setText("");
            contactField.setText("");
            emailField.setText("");
            outputArea.setText("");
        } else if (e.getSource() == backButton) {
            parentFrame.setVisible(true);
            dispose();
        }
    }

    private boolean isValidPassword(String password) {
        if (password.length() < 8) return false;
        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        boolean hasDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpperCase = true;
            if (Character.isLowerCase(c)) hasLowerCase = true;
            if (Character.isDigit(c)) hasDigit = true;
        }
        return hasUpperCase && hasLowerCase && hasDigit;
    }

    private int generatePlayerId() {
        return ++playerIdCounter;  
    }

    private int generateCoachId() {
        return ++coachIdCounter;  }

    public static void main(String[] args) {
        new SportsRegistrationForm(new FrontPage());
    }
}
