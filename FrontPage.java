import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class FrontPage extends JFrame implements ActionListener {
    private JButton loginButton, registerButton;
    private BufferedImage backgroundImage;

    public FrontPage() {
        setTitle("Sports Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        
        try {
            backgroundImage = ImageIO.read(new File("C:\\Users\\aishd\\Downloads\\volley ball.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        
        BackgroundPanel backgroundPanel = new BackgroundPanel();
        backgroundPanel.setLayout(new BorderLayout());

       
        JLabel titleLabel = new JLabel("Welcome to Sports Management System - Volleyball", JLabel.CENTER);
        titleLabel.setFont(new Font("Algerian", Font.BOLD, 30));
        titleLabel.setForeground(Color.YELLOW);
        backgroundPanel.add(titleLabel, BorderLayout.NORTH);

        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonPanel.setOpaque(false);
        loginButton = new JButton("Login");
        loginButton.setPreferredSize(new Dimension(150, 60)); 
        loginButton.setBackground(new Color(70, 130, 180)); 
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(this);
        registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(150, 60)); 
        registerButton.setBackground(new Color(70, 130, 180)); 
        registerButton.setForeground(Color.WHITE);
        registerButton.addActionListener(this);
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        backgroundPanel.add(buttonPanel, BorderLayout.CENTER);

        setContentPane(backgroundPanel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            new LoginPage(this);
            dispose();
        } else if (e.getSource() == registerButton) {
            new SportsRegistrationForm(this);
            dispose();
        }
    }

    public static void main(String[] args) {
        new FrontPage();
    }

    private class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }
}
