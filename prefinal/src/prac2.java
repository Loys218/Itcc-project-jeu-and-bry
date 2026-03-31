import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class prac2 extends JFrame{
    private JButton PROCEEDButton;
    private JList list1;
    private JList list2;
    private JList list3;
    private JPanel mainpanel2;

    public prac2() {
        setTitle("RUSSI MOTOR");
        setContentPane(mainpanel2);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500,500);
        setLocationRelativeTo(null);
        setVisible(true);
        PROCEEDButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new prac3(); setVisible(true);

            }
        });
    }

    static void main() {
        new prac2();
    }
}
