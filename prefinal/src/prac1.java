import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class prac1 extends JFrame {
    private JTextField textField2;
    private JTextField Age;
    private JButton ENTERButton;
    private JButton PROCEEDButton;
    private JPanel mainpanel;
    private JTextField Username;

    public prac1() {
        setTitle("RUSSI MOTOR");
        setContentPane(mainpanel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500,500);
        setLocationRelativeTo(null);
        setVisible(true);
        ENTERButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {


                String username = Username.getText();
                String age = Age.getText();
                JOptionPane.showMessageDialog(prac1.this , "USERNAME: " + username + "\nAGE: " + age + "\nEMAIL CONFIRMED!");

            }
        });
        PROCEEDButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new prac2(); setVisible(true);
            }
        });
    }

    static void main() {
        new prac1();
    }
}