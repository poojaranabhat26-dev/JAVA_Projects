import javax.swing.*;
import java.awt.event.*;

public class SwingEventLab {
    public static void main(String[] args) {
        // Creating the Frame
        JFrame frame = new JFrame("Event Handling Lab");
        
        // Creating Components
        JLabel label = new JLabel("Click the button to see a message");
        label.setBounds(50, 50, 250, 30);
        
        JButton button = new JButton("Click Me");
        button.setBounds(50, 100, 100, 30);
        
        // Event Handling: Adding an ActionListener
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Button Clicked Successfully!");
                JOptionPane.showMessageDialog(frame, "Hello! This is an Event.");
            }
        });

        // Adding components to frame
        frame.add(label);
        frame.add(button);
        
        // Setting frame properties
        frame.setSize(400, 300);
        frame.setLayout(null); // Simple Null Layout
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}