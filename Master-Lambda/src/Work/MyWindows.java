package Work;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseMotionListener;

public class MyWindows {

    public static void main(String[] args) {

        //Windows: object Frame
        JFrame frame = new JFrame("MyWindows");
        frame.setSize(400,400);
        frame.setLayout(new FlowLayout());



        //Create button and add Jframe
        JButton button = new JButton("Click Me!!!!");

        button.addActionListener((e) -> {
            System.out.println("Button Click");
            JOptionPane.showMessageDialog(null,"Hey, Google Button Click");

        });

//        button.addMouseMotionListener();
//        MouseMotionListener

        frame.add(button);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
