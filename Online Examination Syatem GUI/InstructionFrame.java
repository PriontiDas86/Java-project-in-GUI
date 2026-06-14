import javax.swing.*;
import java.awt.*;

public class InstructionFrame extends JFrame {

    public InstructionFrame(String cat) {
        setTitle("Instructions — " + cat);
        setSize(380, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(15, 15, 25));

        
        JLabel header = new JLabel("  📋  " + cat + " — Instructions", SwingConstants.LEFT);
        header.setFont(new Font("SansSerif", Font.BOLD, 14));
        header.setForeground(new Color(232, 213, 183));
        header.setBackground(new Color(26, 26, 46));
        header.setOpaque(true);
        header.setPreferredSize(new Dimension(0, 44));

        
        JTextArea rules = new JTextArea(
            "  ✗  No cheating allowed\n" +
            "  ⏱  Time limited per question\n" +
            "  ⚡  Auto-submit when time ends"
        );
        rules.setFont(new Font("SansSerif", Font.PLAIN, 13));
        rules.setForeground(new Color(190, 186, 170));
        rules.setBackground(new Color(22, 21, 38));
        rules.setEditable(false);
        rules.setMargin(new Insets(16, 18, 16, 18));
        rules.setLineWrap(true);

        
        JButton btn = new JButton("Start Exam →");
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(new Color(83, 74, 183));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(0, 42));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> { new ExamFrame(cat); dispose(); });

        root.add(header, BorderLayout.NORTH);
        root.add(rules,  BorderLayout.CENTER);
        root.add(btn,    BorderLayout.SOUTH);

        add(root);
        setVisible(true);
    }}
