
import javax.swing.JOptionPane;

public class Dialogue_window {
    public static void main(String[] args) {
        
        String name = JOptionPane.showInputDialog( "input your name", "Type here");

        JOptionPane.showMessageDialog(null, "wrong password!","warning",0);
        System.out.println(name);

        int choice = JOptionPane.showConfirmDialog(null,"Do you want to quit?", "quit",JOptionPane.YES_NO_CANCEL_OPTION);
        System.out.println(choice);

        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
        else System.out.println("Not quited");
    }    
}
