import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class Myframe extends JFrame {

    Myframe() {
        this.setVisible(true);
        this.setSize(420, 420);
        this.setTitle("First Swing");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon image = new ImageIcon("logo.png");
        this.setIconImage(image.getImage());
        this.getContentPane().setBackground(Color.black);
        

    }
}
