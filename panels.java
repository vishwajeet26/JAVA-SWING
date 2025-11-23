import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Image;
import java.awt.Label;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class panels {
    public static void main(String[] args) {
        ImageIcon image = new ImageIcon("pizza.png");
        Image scaledImage = image.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel label = new JLabel();
        JLabel label2 = new JLabel();
        JLabel label3 = new JLabel();

        JPanel redPanel = new JPanel();
        JPanel bluePanel = new JPanel();
        JPanel greenPanel = new JPanel();

        label.setIcon(new ImageIcon(scaledImage));
        label2.setIcon(new ImageIcon(scaledImage));
        label3.setIcon(new ImageIcon(scaledImage));

        redPanel.setLayout(new BorderLayout());
        bluePanel.setLayout(new BorderLayout());
        greenPanel.setLayout(new BorderLayout());
        
       
        redPanel.setBackground(Color.RED);
        redPanel.setBounds(0,0,250,250);
        label.setVerticalAlignment(JLabel.TOP);
        redPanel.add(label);

       
        bluePanel.setBackground(Color.BLUE);
        bluePanel.setBounds(250,0,250,250);    
        label2.setVerticalAlignment(JLabel.TOP);
        bluePanel.add(label2); 
        
        greenPanel.setBackground(Color.GREEN);
        greenPanel.setBounds(0,250,500,250);
        label3.setVerticalAlignment(JLabel.TOP);
        greenPanel.add(label3);


        JFrame frame = new JFrame("Hellow World");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setSize(400,400);

        frame.setLayout(null);
        frame.add(redPanel);
        frame.add(bluePanel);
        frame.add(greenPanel);

    }
}
