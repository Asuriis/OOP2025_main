import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.*;

public class CourseProject {
    public static void main(String[] args){
        
        JFrame frame = new JFrame("Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        frame.setContentPane(panel);
        frame.setSize(300,300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.insets = new Insets(10, 10, 10, 10);
        c.anchor = GridBagConstraints.WEST;

        JLabel test = new JLabel("Test");
        JLabel label = new JLabel("Hello");

        test.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(test, c);
        panel.add(label, 
        new GBC(200,0).anchor(GridBagConstraints.EAST));









        /*JButton button = new JButton("Click Me!");
        JButton button2 = new JButton("Clicka tähään!");
        JLabel label = new JLabel("Hello");
        JLabel label2 = new JLabel("Hei hei");

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                label.setText("VAMK");
            }
        });
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String time = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                label2.setText(time);
            }
        });

        frame.add(label);
        frame.add(label2);
        frame.add(button);
        frame.add(button2);*/
    }
}