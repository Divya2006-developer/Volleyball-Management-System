import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;



public class LoginPage extends JFrame implements ActionListener {
    private JTextField tfield1;
    private JPasswordField pf1;
    private JButton loginButton, backButton;
    private JRadioButton coachRadioButton, playerRadioButton;
    private ButtonGroup roleGroup;
    private JFrame parentFrame;

    public LoginPage(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        setTitle("Login Page");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 10, 10));
        setLocationRelativeTo(parentFrame);

        JLabel label1 = new JLabel("Login Page", SwingConstants.CENTER);
        label1.setFont(new Font("Algerian", Font.BOLD, 20));
        label1.setForeground(Color.BLACK);
        add(label1);
        add(new JLabel());

        JLabel label2 = new JLabel("Username:");
        label2.setFont(new Font("Arial", Font.PLAIN, 16));
        label2.setForeground(Color.BLACK);
        tfield1 = new JTextField();
        add(label2);
        add(tfield1);

        JLabel label3 = new JLabel("Password:");
        label3.setFont(new Font("Arial", Font.PLAIN, 16));
        label3.setForeground(Color.BLACK);
        pf1 = new JPasswordField();
        add(label3);
        add(pf1);


        JLabel label4 = new JLabel("Login As:");
        label4.setFont(new Font("Arial", Font.PLAIN, 16));
        label4.setForeground(Color.BLACK);
        add(label4);

        JPanel rolePanel = new JPanel(new FlowLayout());
        coachRadioButton = new JRadioButton("Coach");
        playerRadioButton = new JRadioButton("Player");
        roleGroup = new ButtonGroup();
        roleGroup.add(coachRadioButton);
        roleGroup.add(playerRadioButton);
        rolePanel.add(coachRadioButton);
        rolePanel.add(playerRadioButton);
        add(rolePanel);
        add(new JLabel());
        
        loginButton = new JButton("Login");
        loginButton.addActionListener(this);
        add(new JLabel());
        add(loginButton);

        backButton = new JButton("Back");
        backButton.addActionListener(this);
        add(new JLabel());
        add(backButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String username = tfield1.getText();
            String password = new String(pf1.getPassword());

            if (validateLogin(username, password)) {
                if (playerRadioButton.isSelected()) {
                    new PlayerOptionPage(this); 
                } else if (coachRadioButton.isSelected()) {
                    new CoachOptionsPage(this);
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == backButton) {
            parentFrame.setVisible(true);
            dispose();
        }
    }

    private boolean validateLogin(String username, String password) {
        boolean isValid = false;
        try {
            String url = "jdbc:mysql://localhost:3306/sportsmanagement";
            String dbUsername = "root";
            String dbPassword = "Sivanselvi@06";

           
            Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
            String query = "SELECT * FROM registration WHERE name = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            
            if (rs.next()) {
                isValid = true;
            }

            rs.close();
            pstmt.close();
            conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return isValid;
    }

    public static void main(String[] args) {
        new LoginPage(new FrontPage()); 
    }
}
