import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class SwingCalculator3 extends JFrame implements ActionListener {
    JTextField t1, t2, t3;
    JCheckBox add, sub, mul, div;
    JButton calc;
    SwingCalculator3() {
        setTitle("Calculator");
        setSize(300,250);
        setLayout(new GridLayout(6,1));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        t1 = new JTextField();
        add(t1);
        t2 = new JTextField();
        add(t2);
        JPanel p = new JPanel();
        add = new JCheckBox("+");
        sub = new JCheckBox("-");
        mul = new JCheckBox("*");
        div = new JCheckBox("/");
        p.add(add);
        p.add(sub);
        p.add(mul);
        p.add(div);
        add(p);
        calc = new JButton("Calculate");
        calc.addActionListener(this);
        add(calc);
        t3 = new JTextField();
        add(t3);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        double a = Double.parseDouble(t1.getText());
        double b = Double.parseDouble(t2.getText());
        double r = 0;
        if(add.isSelected())
            r = a + b;
        if(sub.isSelected())
            r = a - b;
        if(mul.isSelected())
            r = a * b;
        if(div.isSelected())
            r = a / b;
        t3.setText(String.valueOf(r));
    }
    public static void main(String[] args) {
        new SwingCalculator3();
    }
}