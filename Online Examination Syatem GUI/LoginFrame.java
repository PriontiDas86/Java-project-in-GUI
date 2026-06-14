
  import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public static String currentUser = ""; 

    JTextField userField;
    JPasswordField passField;

    public LoginFrame() {

        setTitle("Login");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(153, 204, 255));

        JLabel title = new JLabel("User Login");
        title.setBounds(130, 30, 200, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 90, 100, 25);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(150, 90, 150, 25);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 130, 100, 25);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 130, 150, 25);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(130, 180, 120, 35);
        add(loginBtn);

        loginBtn.addActionListener(e -> {

            String user = userField.getText();
            String pass = new String(passField.getPassword());

            FileHandler fh = new FileHandler();

            if (fh.checkUser(user, pass)) {

                currentUser = user;

                JOptionPane.showMessageDialog(null, "Login Successful!");

                new CategoryFrame();
                dispose();

            } else {
                JOptionPane.showMessageDialog(null, "Invalid Username or Password!");
            }
        });

        setVisible(true);
    }
}


