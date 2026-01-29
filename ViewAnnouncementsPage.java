import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewAnnouncementsPage extends JFrame {
    private JTextArea announcementsArea;
    private JButton backButton;
    private JFrame parentFrame;

    public ViewAnnouncementsPage(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("View Announcements");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);
      
        JLabel titleLabel = new JLabel("Announcements", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Algerian", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        announcementsArea = new JTextArea();
        announcementsArea.setEditable(false);
        announcementsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        fetchAnnouncements();
        add(new JScrollPane(announcementsArea), BorderLayout.CENTER);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(70, 130, 180)); 
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentFrame.setVisible(true);
                dispose();
            }
        });
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void fetchAnnouncements() {
        StringBuilder announcements = new StringBuilder();
        try {
           
            String url = "jdbc:mysql://localhost:3306/sportsmanagement";
            String username = "root";
            String password = "Sivanselvi@06";
            
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            String query = "SELECT * FROM announcements";
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                announcements.append(String.format("Match ID: %d%nDate: %s%nTime: %s%nName: %s%nPlace: %s%n%n",
                    rs.getInt("match_id"),
                    rs.getString("match_date"),
                    rs.getString("match_time"),
                    rs.getString("match_name"),
                    rs.getString("match_place")));
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            announcements.append("Error retrieving announcements.");
        }

        announcementsArea.setText(announcements.toString());
    }
}

