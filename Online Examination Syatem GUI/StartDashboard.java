import javax.swing.*;
import java.awt.*;

public class StartDashboard extends JFrame {

    public StartDashboard() {
        setTitle("Online Exam System");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(58,123,213));

        JLabel title = new JLabel("ONLINE EXAM SYSTEM", SwingConstants.CENTER);
        title.setBounds(100, 80, 450, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JButton login = new JButton("Login");
        JButton reg = new JButton("Register");

        login.setBounds(220, 180, 200, 45);
        reg.setBounds(220, 250, 200, 45);

        style(login);
        style(reg);

        login.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        reg.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        panel.add(title);
        panel.add(login);
        panel.add(reg);

        add(panel);
        setVisible(true);
    }

    void style(JButton b){
        b.setFont(new Font("Segoe UI", Font.BOLD, 16));
        b.setBackground(Color.WHITE);
        b.setFocusPainted(false);
    }

    public static void main(String[] args) {
        new StartDashboard();
    }
}