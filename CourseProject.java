import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.*;
import javax.swing.*;

public class CourseProject {
    public static void main(String[] args){
        
        JFrame frame = new JFrame("Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel(new GridBagLayout());

        frame.setContentPane(panel);
        frame.setSize(600,400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        //Instantiate objects here
        JLabel labelRec = new JLabel("Recipient");
        JLabel labelGift = new JLabel("Gift");
        JLabel labelBrand = new JLabel("Brand");
        JLabel labelCost = new JLabel("Cost");

        JTextField recField = new JTextField("Enter name", 16);
        JTextField giftField = new JTextField("Enter gift", 16);
        JTextField brandField = new JTextField("Enter brand", 16);
        JTextField costField = new JTextField("Enter cost", 16);

        JButton confButton = new JButton();

        JTextArea giftList = new JTextArea(5, 1);

        labelRec.setFont(new Font("Segoe Script", Font.CENTER_BASELINE, 12));
        labelGift.setFont(new Font("Palatino Linotype", Font.CENTER_BASELINE, 12));
        labelBrand.setFont(new Font("Gabriola", Font.CENTER_BASELINE, 12));
        labelCost.setFont(new Font("Segoe Script", Font.CENTER_BASELINE, 12));

        //Add Objects
        panel.add(labelRec, 
        new GBC(0,0).anchor(GridBagConstraints.CENTER));
        panel.add(labelGift, 
        new GBC(0,1).anchor(GridBagConstraints.CENTER));
        panel.add(labelBrand, 
        new GBC(0,2).anchor(GridBagConstraints.CENTER));
        panel.add(labelCost, 
        new GBC(0,3).anchor(GridBagConstraints.CENTER));

        panel.add(recField, 
        new GBC(1,0).anchor(GridBagConstraints.CENTER));
        panel.add(giftField, 
        new GBC(1,1).anchor(GridBagConstraints.CENTER));
        panel.add(brandField, 
        new GBC(1,2).anchor(GridBagConstraints.CENTER));
        panel.add(costField, 
        new GBC(1,3).anchor(GridBagConstraints.CENTER));

        panel.add(confButton, 
        new GBC(0,4).anchor(GridBagConstraints.CENTER));

        panel.add(giftList,
        new GBC(0,5).anchor(GridBagConstraints.CENTER));

        //Print info to list
        confButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String rec = recField.getText();
            String gift = giftField.getText();
            String brand = brandField.getText();
            String cost = costField.getText();
            
            //Check for an integer value for cost
            try {
            int value = Integer.parseInt(cost.trim());
            Gift present = new Gift(rec, gift, brand, value);
            giftList.append(present.getGift()+"\n");
            } catch (NumberFormatException errorInt) {
                System.err.println("Not valid, enter a non integer number");
            }
        }
        });

        recField.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            recField.setText("");
            costField.setText("Button was clicked!");
            }
        });

        //make sure everything is displayed
        panel.revalidate(); 
        panel.repaint();
    }
}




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