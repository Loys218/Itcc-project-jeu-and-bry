import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class prac3 extends JFrame{
    private JTextField Name;
    private JTextField Con;
    private JTextField Add;
    private JTextField Motor;
    private JTextField Price;
    private JTextField Down;
    private JButton ENTERButton;
    private JPanel mainpanel3;
    private JLabel total;

    public prac3() {
        setTitle("RUSSI MOTOR");
        setContentPane(mainpanel3);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500,500);
        setLocationRelativeTo(null);
        setVisible(true);
        ENTERButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new prac2(); setVisible(true);
                add();
                String name = Name.getText();
                String add = Add.getText();
                String con = Con.getText();
                String motor = Motor.getText();
                JOptionPane.showMessageDialog(prac3.this, "NAME: " + name + "\nADDRESS: " + add + "\nCONTACT: " + con + "\nMOTOR: " +
                        motor);

            }
        });

    }
    public void add(){
        try {
            double PRICE = Double.parseDouble(Price.getText());
            double DOWN = Double.parseDouble(Down.getText());
            double totall = PRICE - DOWN;
            total.setText(String.valueOf(totall));
        } catch (NumberFormatException e) {
            total.setText("Invalid");
        }


    }

    static void main() {
        new prac3();
    }

}
