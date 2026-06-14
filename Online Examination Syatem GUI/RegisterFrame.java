import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    JTextField userField;
    JPasswordField passField;

    public RegisterFrame() {

        setTitle("Register");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null); // center screen
        getContentPane().setBackground(new Color(102, 204, 255));

        JLabel title = new JLabel("Create Account");
        title.setBounds(110, 30, 200, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 100, 100, 25);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(150, 100, 150, 25);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 140, 100, 25);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 140, 150, 25);
        add(passField);

        JButton regBtn = new JButton("Register");
        regBtn.setBounds(130, 200, 120, 35);
        regBtn.setBackground(Color.WHITE);
        regBtn.setForeground(Color.BLUE);
        regBtn.setFocusPainted(false);
        add(regBtn);

        
        regBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());

            FileHandler fh = new FileHandler();
            fh.saveUser(user, pass);

            JOptionPane.showMessageDialog(null, "Registration Successful!");

            new LoginFrame(); 
            dispose();
        });

        setVisible(true);
    }
}

