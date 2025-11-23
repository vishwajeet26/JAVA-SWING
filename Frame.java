import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class Frame extends JFrame {
    public Frame(String title) {
        ImageIcon image = new ImageIcon("doge-id.jpeg");
        this.setTitle(title);
        this.setIconImage(image.getImage());
        this.getContentPane().setBackground(Color.PINK);
        this.setSize(400, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setVisible(true);
    }
}
