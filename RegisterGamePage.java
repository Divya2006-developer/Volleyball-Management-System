import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class RegisterGamePage extends JFrame implements ActionListener {
    private JTextField playerIdField, matchIdField, matchDateField, matchTimeField, matchPlaceField;
    private JComboBox<String> matchNameComboBox;
    private JButton registerButton, backButton;
    private JFrame parentFrame;

    public RegisterGamePage(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("Register Game");
        setSize(800, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 2, 10, 10));
        setLocationRelativeTo(null);

        JLabel playerIdLabel = new JLabel("Player ID:");
        playerIdField = new JTextField();
        add(playerIdLabel);
        add(playerIdField);

        JLabel matchIdLabel = new JLabel("Match ID:");
        matchIdField = new JTextField();
        add(matchIdLabel);
        add(matchIdField);

        JLabel matchDateLabel = new JLabel("Match Date:");
        matchDateField = new JTextField();
        add(matchDateLabel);
        add(matchDateField);

        JLabel matchTimeLabel = new JLabel("Match Time:");
        matchTimeField = new JTextField();
        add(matchTimeLabel);
        add(matchTimeField);

        JLabel matchNameLabel = new JLabel("Name of the Match:");
        String[] matchNames = {"Anna University - InterZonal", " InterCollage-Volleyball Match", "State Level-Volleyball Match", "District Level-Womens Volleyball Match", "Dakshin Sahodhaya-InterSchool Competition","State Level II - Men","Anna University Zonal-Semi Finals"};
        matchNameComboBox = new JComboBox<>(matchNames);
        add(matchNameLabel);
        add(matchNameComboBox);

        JLabel matchPlaceLabel = new JLabel("Place:");
        matchPlaceField = new JTextField();
        add(matchPlaceLabel);
        add(matchPlaceField);

        registerButton = new JButton("Register");
        registerButton.addActionListener(this);
        add(registerButton);

        backButton = new JButton("Back");
        backButton.addActionListener(this);
        add(backButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            String playerId = playerIdField.getText();
            String matchId = matchIdField.getText();
            String matchDate = matchDateField.getText();
            String matchTime = matchTimeField.getText();
            String matchName = (String) matchNameComboBox.getSelectedItem();
            String matchPlace = matchPlaceField.getText();

            try {
                String url = "jdbc:mysql://localhost:3306/sportsmanagement";
                String username = "root";
                String password = "Sivanselvi@06";

                Connection conn = DriverManager.getConnection(url, username, password);
                String query = "INSERT INTO registergame (player_id, match_id, match_date, match_time, match_name, match_place) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, playerId);
                pstmt.setString(2, matchId);
                pstmt.setString(3, matchDate);
                pstmt.setString(4, matchTime);
                pstmt.setString(5, matchName);
                pstmt.setString(6, matchPlace);
                pstmt.executeUpdate();

                pstmt.close();
                conn.close();

                JOptionPane.showMessageDialog(this, "Game Registered Successfully!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error registering game.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == backButton) {
            parentFrame.setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        new RegisterGamePage(new PlayerOptionPage(new FrontPage()));
    }
}

