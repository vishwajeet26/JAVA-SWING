package button;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class MyFrame extends JFrame implements ActionListener {
    JButton button;
    JLabel label;

    MyFrame() {
        ImageIcon image = new ImageIcon("pizza.png");
        Image scaledImage = image.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);

        button = new JButton();
        label = new JLabel();

        label.setIcon(new ImageIcon(scaledImage));
        label.setText("You clicked the button!");
        label.setVisible(false);
        label.setBounds(100, 220, 250, 100);   // <-- IMPORTANT

        button.setBounds(100, 100, 250, 100);
        button.addActionListener(this);        // <-- IMPORTANT
        button.setText("Click me");
        button.setFont(new Font("Mv Boli", Font.ITALIC, 30));
        button.setFocusable(false);
        button.setIcon(new ImageIcon(scaledImage));
        button.setHorizontalAlignment(JButton.LEFT);
        button.setForeground(Color.pink);
        button.setBackground(Color.gray);
        button.setBorder(BorderFactory.createEtchedBorder());

        this.add(button);
        this.add(label);

        this.setTitle("My Button Frame");
        this.setSize(500, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            System.out.println("Button clicked");
            label.setVisible(!label.isVisible());
        }
    }
}
