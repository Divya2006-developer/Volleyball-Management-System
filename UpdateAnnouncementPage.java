import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateAnnouncementPage extends JFrame implements ActionListener {
    private JTextField existingMatchIdField, newMatchIdField, newMatchDateField, newMatchTimeField, newMatchNameField, newMatchPlaceField;
    private JButton updateButton, backButton;
    private JFrame parentFrame;

    public UpdateAnnouncementPage(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("Update Tournament");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 2, 10, 10));
        setLocationRelativeTo(null);

        JLabel existingMatchIdLabel = new JLabel("Existing Match ID:");
        existingMatchIdField = new JTextField();
        add(existingMatchIdLabel);
        add(existingMatchIdField);

        JLabel newMatchIdLabel = new JLabel("New Match ID:");
        newMatchIdField = new JTextField();
        add(newMatchIdLabel);
        add(newMatchIdField);

        JLabel newMatchDateLabel = new JLabel("New Match Date:");
        newMatchDateField = new JTextField();
        add(newMatchDateLabel);
        add(newMatchDateField);

        JLabel newMatchTimeLabel = new JLabel("New Match Time:");
        newMatchTimeField = new JTextField();
        add(newMatchTimeLabel);
        add(newMatchTimeField);

        JLabel newMatchNameLabel = new JLabel("New Name of the Match:");
        newMatchNameField = new JTextField();
        add(newMatchNameLabel);
        add(newMatchNameField);

        JLabel newMatchPlaceLabel = new JLabel("New Place:");
        newMatchPlaceField = new JTextField();
        add(newMatchPlaceLabel);
        add(newMatchPlaceField);

        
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
           
            String existingMatchId = existingMatchIdField.getText();
            String newMatchId = newMatchIdField.getText();
            String newMatchDate = newMatchDateField.getText();
            String newMatchTime = newMatchTimeField.getText();
            String newMatchName = newMatchNameField.getText();
            String newMatchPlace = newMatchPlaceField.getText();

            try {
                
                String url = "jdbc:mysql://localhost:3306/sportsmanagement";
                String username = "root";
                String password = "Sivanselvi@06"; 

               
                Connection conn = DriverManager.getConnection(url, username, password);
                String query = "UPDATE announcements SET match_id = ?, match_date = ?, match_time = ?, match_name = ?, match_place = ? WHERE match_id = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, newMatchId);
                pstmt.setString(2, newMatchDate);
                pstmt.setString(3, newMatchTime);
                pstmt.setString(4, newMatchName);
                pstmt.setString(5, newMatchPlace);
                pstmt.setString(6, existingMatchId);
                int updated = pstmt.executeUpdate();

                pstmt.close();
                conn.close();

                if (updated > 0) {
                    JOptionPane.showMessageDialog(this, "Announcement Updated Successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "No match found with the given Existing Match ID.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error updating announcement.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == backButton) {
            parentFrame.setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        UpdateAnnouncementPage updateAnnouncementPage = new UpdateAnnouncementPage(new CoachOptionsPage());
    }
}
