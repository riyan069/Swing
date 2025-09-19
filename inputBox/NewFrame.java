package Swing;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class NewFrame extends JFrame {

    private ImageIcon icon, label_img;
    private Container c;
    private JLabel user_label, pass_label, label_back;
    private Font f;
    // private Image img;

    // public void back_img(){
    //     img = new Image("label_back.png");
    // }
    public void initComp() {
        icon = new ImageIcon("penIcon.png");
        this.setIconImage(icon.getImage());

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.BLACK);

        f = new Font("MV Boli", Font.PLAIN, 14);

        user_label = new JLabel("Enter your username: ");
        user_label.setBounds(100, 100, 200, 20);
        user_label.setForeground(Color.white);
        user_label.setFont(f);
        user_label.setOpaque(true);
        user_label.setBackground(Color.darkGray);
        user_label.setToolTipText("Enter your username");
        c.add(user_label);

        pass_label = new JLabel("Enter your password: ");
        pass_label.setBounds(100, 120, 200, 20);
        pass_label.setForeground(Color.white);
        pass_label.setFont(f);
        pass_label.setOpaque(true);
        pass_label.setBackground(Color.darkGray);
        c.add(pass_label);

        label_img = new ImageIcon("label_back.jpg");
        label_back = new JLabel(label_img);
        label_back.setBounds(19,23,label_img.getIconWidth() - 400,label_img.getIconHeight() - 150);
        c.add(label_back);
    }

    NewFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(200, 50, 400, 400);
        setTitle("New Frame");
        setResizable(false);
        
        initComp();
    }

    public static void main(String[] args) {
        NewFrame frame = new NewFrame();
        frame.setVisible(true);

        // nf frame2 = new nf();
        // frame2.setVisible(true);
    }
}

// class nf extends NewFrame {
//     nf() {
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setBounds(100, 50, 300, 300);
//         setTitle("Frame 2nd");
//         setResizable(false);
//         ImageIcon icon = new ImageIcon("logo.png");
//         // this.setIconImage(icon.getImage());
//     }
// }
