
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PlayerOptionPage extends JFrame implements ActionListener {
    private JButton viewAnnouncementsButton, registerNewGameButton, updateProfileButton, backButton;
    private JFrame parentFrame;

    public PlayerOptionPage(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("Player Options");
        setSize(600, 500); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 10, 10));
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Player Options", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Algerian", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLACK);
        add(titleLabel);

        
        viewAnnouncementsButton = new JButton("View Announcements");
        viewAnnouncementsButton.addActionListener(this);
        add(viewAnnouncementsButton);

        registerNewGameButton = new JButton("Register New Game");
        registerNewGameButton.addActionListener(this);
        add(registerNewGameButton);

        updateProfileButton = new JButton("Update Profile");
        updateProfileButton.addActionListener(this);
        add(updateProfileButton);

        backButton = new JButton("LogOut");
        backButton.addActionListener(this);
        add(backButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == viewAnnouncementsButton) {
            new ViewAnnouncementsPage(this);
            dispose();
        } else if (e.getSource() == registerNewGameButton) {
            new RegisterGamePage(this);
        } else if (e.getSource() == updateProfileButton) {
            new UpdateProfilePage(this); 
            dispose();
        } else if (e.getSource() == backButton) {
            parentFrame.setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        new PlayerOptionPage(new FrontPage());
    }
}
