
import java.awt.*;

import javax.swing.*;
import javax.swing.border.Border;

public class SwingMain {

    public static void main(String[] args) {

        Border border = BorderFactory.createLineBorder(Color.GREEN, 3);
        JLabel label  = new JLabel();
        label.setText("Hello World");

        ImageIcon imageIcon = new ImageIcon("pizza.png");
        Image scaled = imageIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        label.setIcon(new ImageIcon(scaled));

        // for text position
        label.setHorizontalTextPosition(JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.TOP);
        // for complete label allignment
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        label.setForeground(Color.BLUE);
        label.setFont(new Font("MV Boli", Font.ITALIC, 20));

        label.setBorder(border);
        // set background color
        label.setBackground(Color.black);
        label.setOpaque(true);
        // set size of label
        // label.setBounds(0, 0, 200, 200);

        JFrame frame = new JFrame("My First Swing");
        ImageIcon image = new ImageIcon("doge-id.jpeg");
        frame.setIconImage(image.getImage());
        frame.getContentPane().setBackground(Color.PINK);

        frame.add(label);

        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // frame.setResizable(false);
        // frame.setLayout(null);

        frame.setVisible(true);
        frame.pack();


        
    }
}
