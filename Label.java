
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
public class Label {

    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setVisible(true);
        frame.setSize(420, 420);
        frame.setTitle("First Swing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon image = new ImageIcon("logo.png");
        frame.setIconImage(image.getImage());
        frame.getContentPane().setBackground(Color.black);
    

        ImageIcon image2 = new ImageIcon("labelPic.jpg");
        Image scaledImage = image2.getImage().getScaledInstance(170, 170, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);


        JLabel label = new JLabel("This is label");
        frame.add(label);
        label.setForeground(Color.white);
        label.setIcon(scaledIcon);
        label.setFont(new Font("MV Boli", Font.PLAIN, 20));
        label.setHorizontalTextPosition(JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.TOP);
        label.setIconTextGap(05);
        label.setBackground(Color.darkGray);
        label.setOpaque(true);
 

    }
}
