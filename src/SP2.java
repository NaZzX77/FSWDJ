import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SP2 extends JPanel implements ActionListener {

    SP2() {
        Button b = new Button("btn1");
        add(b);
        b.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("btn1")) {
            System.out.println("Button pressed");
        } else {
            System.out.println("not pressed");
        }
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Btnclick1");
        SP2 panel = new SP2();
        f.add(panel);
        f.setSize(200, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}