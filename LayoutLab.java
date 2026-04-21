import javax.swing.*;
import java.awt.*;

public class LayoutLab {
    public static void main(String[] args) {
        JFrame f = new JFrame("GridLayout Demo");
        
        // Setting GridLayout with 3 rows and 2 columns
        f.setLayout(new GridLayout(3, 2, 10, 10)); 

        f.add(new JLabel("Username:"));
        f.add(new JTextField());
        
        f.add(new JLabel("Password:"));
        f.add(new JPasswordField());
        
        f.add(new JButton("Login"));
        f.add(new JButton("Reset"));

        f.setSize(300, 150);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}