package newWindow;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class Window extends JFrame implements ActionListener {
    JButton button;
    Window (){
        button = new JButton("Open New window");
        button.setBounds(100, 100, 200, 50);
        button.addActionListener(this);

        this.add(button);
        this.setTitle("New Window");
        this.setSize(400, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == button){
            this.dispose();
            new NewWindow();
            
        }
    }
    }
