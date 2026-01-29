import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewStudentDetailsPage extends JFrame {
    private JTextArea detailsArea;
    private JButton backButton;
    private JFrame parentFrame;

    public ViewStudentDetailsPage(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("View Student Details");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);

        
        JLabel titleLabel = new JLabel("Student Details", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Algerian", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

       
        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        fetchStudentDetails();
        add(new JScrollPane(detailsArea), BorderLayout.CENTER);

        
        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(70, 130, 180)); // Steel blue background
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> {
            parentFrame.setVisible(true);
            dispose();
        });
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void fetchStudentDetails() {
        StringBuilder details = new StringBuilder();
        try {
            
            String url = "jdbc:mysql://localhost:3306/sportsmanagement";
            String username = "root";
            String password = "Sivanselvi@06";

           
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            String query = "SELECT * FROM registergame";
            ResultSet rs = stmt.executeQuery(query);

            
            details.append(String.format("%-12s %-12s %-12s %-12s %-20s %-15s%n", "Player ID", "Match ID", "Date", "Time", "Match Name", "\t\t\t\tplace"));
            details.append(String.format("%-12s %-12s %-12s %-12s %-20s %-15s%n", "---------", "--------", "----", "----", "-------------------", "\t\t\t\t-----"));

            while (rs.next()) {
                details.append(String.format("%-12d %-12d %-12s %-12s %-40s %-10s%n",
                        rs.getInt("player_id"),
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
            details.append("Error retrieving student details.");
        }

        detailsArea.setText(details.toString());
    }

    public static void main(String[] args) {
        new ViewStudentDetailsPage(null);
    }
}
