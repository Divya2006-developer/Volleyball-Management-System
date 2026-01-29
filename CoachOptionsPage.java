import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CoachOptionsPage extends JFrame implements ActionListener {
    private JButton createAnnouncementButton, updateAnnouncementButton, viewStudentDetailsButton, updateProfileButton, backButton;
    private JFrame parentFrame;

    public CoachOptionsPage(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("Coach Options");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Coach Options", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Algerian", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLACK);
        add(titleLabel);

        createAnnouncementButton = new JButton("Create Announcement");
        createAnnouncementButton.addActionListener(this);
        add(createAnnouncementButton);

        updateAnnouncementButton = new JButton("Update Announcement");
        updateAnnouncementButton.addActionListener(this);
        add(updateAnnouncementButton);

        viewStudentDetailsButton = new JButton("View Player Details");
        viewStudentDetailsButton.addActionListener(this);
        add(viewStudentDetailsButton);

        updateProfileButton = new JButton("Update Profile");
        updateProfileButton.addActionListener(this);
        add(updateProfileButton);

        backButton = new JButton("LogOut");
        backButton.addActionListener(this);
        add(backButton);

        setVisible(true);
    }

    CoachOptionsPage() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == createAnnouncementButton) {
            new CreateAnnouncementPage(this);
            dispose();
        } else if (e.getSource() == updateAnnouncementButton) {
            new UpdateAnnouncementPage(this);
            dispose();
        } else if (e.getSource() == viewStudentDetailsButton) {
            new ViewStudentDetailsPage(this); 
            dispose();
        } else if (e.getSource() == updateProfileButton) {
            new UpdateProfilePage(this); 
            dispose();
        } else if (e.getSource() == backButton) {
            parentFrame.setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        new CoachOptionsPage(new FrontPage());
    }
}
