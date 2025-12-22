import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.time.*;
import java.util.Date;

public class CourseProject {
    public static void main(String[] args){
        JFrame frame = new JFrame("Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300,300);
        frame.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints;

        JButton button = new JButton("Click Me!");
        JButton button2 = new JButton("Click Me222!");
        JLabel label = new JLabel("Hello");
        JLabel label2 = new JLabel("Hello");

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                LocalDate time = LocalDate.now();
                label.setText("VAMK");
            }
        });
        /*button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                LocalDate time = LocalDate.now();
                label2.setText(time);
            }
        });*/

        frame.add(label);
        frame.add(label2);
        frame.add(button);
        frame.add(button2);

        frame.setVisible(true);
    }
}
