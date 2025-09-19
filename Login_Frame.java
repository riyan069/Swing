
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login_Frame extends JFrame {

    private JFrame frame;
    private JLabel user_lbl, pass_lbl;
    private JTextField user_tf;
    private JPasswordField pass_pf;
    private JButton sbmt, clr;
    private Container c;
    private Font f;

    public void login() {
        f = new Font("MV Boli", Font.PLAIN, 14);

        user_lbl = new JLabel("Username: ");
        user_lbl.setBounds(100, 70, 100, 30);
        user_lbl.setFont(f);
        user_lbl.setForeground(Color.white);
        c.add(user_lbl);

        user_tf = new JTextField();
        user_tf.setFont(f);
        user_tf.setBounds(180, 74, 100, 20);
        c.add(user_tf);

        pass_lbl = new JLabel("Password: ");
        pass_lbl.setBounds(100, 95, 100, 30);
        pass_lbl.setFont(f);
        pass_lbl.setForeground(Color.white);
        c.add(pass_lbl);

        pass_pf = new JPasswordField();
        pass_pf.setFont(f);
        pass_pf.setBounds(180, 98, 100, 20);
        c.add(pass_pf);

        sbmt = new JButton("Login");
        sbmt.setBounds(120, 130, 75, 20);
        c.add(sbmt);

        clr = new JButton("Clear");
        clr.setBounds(205, 130, 75, 20);
        c.add(clr);

        clr.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                user_tf.setText(null);
                pass_pf.setText(null);
            }

        });

        sbmt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                JOptionPane.showMessageDialog(null, "Logged in");
                user_tf.setText(null);
                pass_pf.setText(null);
            }

        });

    }

    Login_Frame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(50, 20, 400, 400);
        setTitle("Login Frame");
        setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.black);

        login();
    }

    public static void main(String[] args) {
        Login_Frame frame = new Login_Frame();
        frame.setVisible(true);

    }
}
