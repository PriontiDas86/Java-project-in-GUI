import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;


public class CertificateFrame extends JFrame {

    public CertificateFrame(int score) {

        setTitle("Certificate");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);
        root.setBorder(new CompoundBorder(
                new LineBorder(new Color(39, 174, 96), 3, true),
                new EmptyBorder(20, 20, 20, 20)
        ));

        
        JLabel title = new JLabel("CERTIFICATE OF ACHIEVEMENT", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 18));
        title.setForeground(new Color(39, 174, 96));

        
        JLabel text = new JLabel("This is to certify that", SwingConstants.CENTER);
        text.setFont(new Font("SansSerif", Font.PLAIN, 13));

        
        JLabel name = new JLabel(LoginFrame.currentUser, SwingConstants.CENTER);
        name.setFont(new Font("Serif", Font.BOLD, 22));
        name.setForeground(new Color(44, 62, 80));

        
        JLabel scoreLbl = new JLabel("Score: " + score, SwingConstants.CENTER);
        scoreLbl.setFont(new Font("SansSerif", Font.BOLD, 14));
        scoreLbl.setForeground(new Color(39, 174, 96));

        
        String status = (score >= 2) ? "PASSED" : "FAILED";
        JLabel result = new JLabel(status, SwingConstants.CENTER);
        result.setFont(new Font("SansSerif", Font.BOLD, 16));
        result.setForeground(status.equals("PASSED") ? new Color(39,174,96) : Color.RED);

        
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        text.setAlignmentX(Component.CENTER_ALIGNMENT);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        result.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(title);
        center.add(Box.createVerticalStrut(10));
        center.add(text);
        center.add(Box.createVerticalStrut(8));
        center.add(name);
        center.add(Box.createVerticalStrut(12));
        center.add(scoreLbl);
        center.add(Box.createVerticalStrut(8));
        center.add(result);

        
        JButton btn = new JButton("Close");
        btn.setBackground(new Color(39, 174, 96));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.addActionListener(e -> dispose());

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.add(btn);

        root.add(center, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);

        add(root);
        setVisible(true);
    }
}
