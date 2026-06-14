
   import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class CategoryFrame extends JFrame {

    private static final String[] CATEGORIES = {
        "Java", "Mathematics",  "Database",
        "Physics", "Chemistry", "English", "Web",
    };

    public CategoryFrame() {
        setTitle("Select Subject");
        setSize(560, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 14));
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(new MatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));

        JLabel logo = new JLabel("Exam Categories");
        logo.setFont(new Font("Serif", Font.BOLD, 20));
        logo.setForeground(new Color(39, 174, 96));
        topBar.add(logo);

        JLabel title = new JLabel("Select Subject", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(39, 174, 96));
        title.setBorder(new EmptyBorder(16, 0, 4, 0));

        JPanel grid = new JPanel(new GridLayout(0, 4, 12, 12));
        grid.setBackground(Color.WHITE);
        grid.setBorder(new EmptyBorder(10, 24, 24, 24));

        for (String cat : CATEGORIES) {
            grid.add(makeCard(cat));
        }

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(Color.WHITE);
        center.add(title, BorderLayout.NORTH);
        center.add(grid,  BorderLayout.CENTER);

        root.add(topBar, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);

        add(root);
        setVisible(true);
    }
 private JPanel makeCard(String name) {
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(110, 80));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1, true),
            new EmptyBorder(10, 8, 10, 8)
        ));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel lbl = new JLabel("<html><center>" + name + "</center></html>", SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lbl.setForeground(new Color(50, 50, 60));

        card.add(lbl, BorderLayout.CENTER);

        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new InstructionFrame(name);
                dispose();
            }
        });

        return card;
    }}


