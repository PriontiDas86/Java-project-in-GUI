import javax.swing.*;

public class ResultFrame extends JFrame {

    public ResultFrame(int score){
        setSize(400,300);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel l=new JLabel("Score: "+score);
        l.setBounds(150,80,200,30);

        JButton c=new JButton("Certificate");
        c.setBounds(120,150,150,40);

        c.addActionListener(e-> new CertificateFrame(score));

        add(l); add(c);
        setVisible(true);
    }

}
       

