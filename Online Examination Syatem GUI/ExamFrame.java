
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

public class ExamFrame extends JFrame {

    ArrayList<Question> questions;
    int i = 0, score = 0, timeLeft = 120; // 2 minutes total

    JLabel lblQuestion, lblTimer, lblProgress;
    JRadioButton o1, o2, o3, o4;
    ButtonGroup bg;
    JButton btnNext;
    javax.swing.Timer timer;
    String category;

    public ExamFrame(String cat) {
        this.category  = cat;
        this.questions = QuestionBank.getByCategory(cat);

        setTitle("Exam — " + cat);
        setSize(580, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);

       
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(26, 26, 46));
        header.setBorder(new EmptyBorder(10, 20, 10, 20));

        lblProgress = new JLabel("Q 1 / " + questions.size());
        lblProgress.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblProgress.setForeground(new Color(160, 156, 200));

        lblTimer = new JLabel("⏱ 2:00");
        lblTimer.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTimer.setForeground(new Color(232, 213, 183));

        header.add(lblProgress, BorderLayout.WEST);
        header.add(lblTimer,    BorderLayout.EAST);

        lblQuestion = new JLabel();
        lblQuestion.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblQuestion.setForeground(new Color(25, 23, 45));
        lblQuestion.setBorder(new EmptyBorder(20, 24, 12, 24));

     
        o1 = new JRadioButton(); o2 = new JRadioButton();
        o3 = new JRadioButton(); o4 = new JRadioButton();

        bg = new ButtonGroup();
        bg.add(o1); bg.add(o2); bg.add(o3); bg.add(o4);

        JPanel optPanel = new JPanel(new GridLayout(4, 1, 0, 8));
        optPanel.setBackground(Color.WHITE);
        optPanel.setBorder(new EmptyBorder(0, 24, 16, 24));
        for (JRadioButton r : new JRadioButton[]{o1, o2, o3, o4}) {
            r.setFont(new Font("SansSerif", Font.PLAIN, 13));
            r.setBackground(Color.WHITE);
            r.setForeground(new Color(50, 48, 70));
            optPanel.add(r);
        }
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(Color.WHITE);
        center.add(lblQuestion, BorderLayout.NORTH);
        center.add(optPanel,    BorderLayout.CENTER);
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 12));
        footer.setBackground(Color.WHITE);
        footer.setBorder(new MatteBorder(1, 0, 0, 0, new Color(230, 228, 220)));

        btnNext = new JButton("Next →");
        btnNext.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnNext.setBackground(new Color(83, 74, 183));
        btnNext.setForeground(Color.WHITE);
        btnNext.setFocusPainted(false);
        btnNext.setBorderPainted(false);
        btnNext.setPreferredSize(new Dimension(120, 36));
        btnNext.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        footer.add(btnNext);
       root.add(header, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);
        add(root);

        loadQuestion();

        btnNext.addActionListener(e -> next());

        timer = new javax.swing.Timer(1000, e -> {
            timeLeft--;
            int m = timeLeft / 60, s = timeLeft % 60;
            lblTimer.setText(String.format("⏱ %d:%02d", m, s));
            if (timeLeft <= 30) lblTimer.setForeground(new Color(220, 50, 50));
            if (timeLeft == 0) {
                ((javax.swing.Timer) e.getSource()).stop();
                finishExam();
            }
        });
        timer.start();

        setVisible(true);
    }

    void loadQuestion() {
        Question q = questions.get(i);
        lblQuestion.setText("<html>Q" + (i+1) + ".  " + q.q + "</html>");
        o1.setText(q.op1); o2.setText(q.op2);
        o3.setText(q.op3); o4.setText(q.op4);
        bg.clearSelection();
        lblProgress.setText("Q " + (i+1) + " / " + questions.size());
        btnNext.setText(i == questions.size() - 1 ? "Finish ✓" : "Next →");
    }

    void next() {
        checkAnswer();
        i++;
        if (i < questions.size()) {
            loadQuestion();
        } else {
            timer.stop();
            finishExam();
        }
    }

    void finishExam() {
        new ResultFrame( score);
        dispose();
    }

    void checkAnswer() {
        int selected = 0;
        if (o1.isSelected()) selected = 1;
        if (o2.isSelected()) selected = 2;
        if (o3.isSelected()) selected = 3;
        if (o4.isSelected()) selected = 4;
        if (selected == questions.get(i).ans) score++;
    }}

   
    
