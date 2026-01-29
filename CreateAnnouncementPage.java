import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class CreateAnnouncementPage extends JFrame implements ActionListener {
    private JTextField matchIdField, matchDateField, matchTimeField, matchNameField, matchPlaceField;
    private JButton createButton, backButton;
    private JFrame parentFrame;

    public CreateAnnouncementPage(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("Create Announcement");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 10, 10));
        setLocationRelativeTo(null);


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
        matchNameField = new JTextField();
        add(matchNameLabel);
        add(matchNameField);

        JLabel matchPlaceLabel = new JLabel("Place:");
        matchPlaceField = new JTextField();
        add(matchPlaceLabel);
        add(matchPlaceField);


        createButton = new JButton("Create");
        createButton.addActionListener(this);
        add(createButton);


        backButton = new JButton("Back");
        backButton.addActionListener(this);
        add(backButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == createButton) {
            String matchId = matchIdField.getText();
            String matchDate = matchDateField.getText();
            String matchTime = matchTimeField.getText();
            String matchName = matchNameField.getText();
            String matchPlace = matchPlaceField.getText();

            if (matchId.isEmpty() || matchDate.isEmpty() || matchTime.isEmpty() || matchName.isEmpty() || matchPlace.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                try {
                    
                    String url = "jdbc:mysql://localhost:3306/sportsmanagement";
                    String username = "root";
                    String password = "Sivanselvi@06";

                    Connection conn = DriverManager.getConnection(url, username, password);
                    String query = "INSERT INTO announcements (match_id, match_date, match_time, match_name, match_place) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement pstmt = conn.prepareStatement(query);
                    pstmt.setString(1, matchId);
                    pstmt.setString(2, matchDate);
                    pstmt.setString(3, matchTime);
                    pstmt.setString(4, matchName);
                    pstmt.setString(5, matchPlace);
                    pstmt.executeUpdate();

                    pstmt.close();
                    conn.close();

                    JOptionPane.showMessageDialog(this, "Announcement Created Successfully!");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error creating announcement.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (e.getSource() == backButton) {
            parentFrame.setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        new CreateAnnouncementPage(new CoachOptionsPage(new FrontPage()));
    }
}
