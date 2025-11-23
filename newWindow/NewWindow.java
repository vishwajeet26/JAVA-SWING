package newWindow;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class NewWindow extends JFrame{
    JLabel label;
     NewWindow() {
      label = new JLabel();
      label.setText("This is a new window");
      this.label.setBounds(100, 100, 200, 50);
      this.add(label);
      this.setTitle("New Window");
      this.setSize(400, 300);
      this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      this.setVisible(true);
   }
}
