import java.awt.*;
import java.awt.event.*;
public class AWTCalculator2 extends Frame implements ActionListener {
    TextField tf1, tf2, tfResult;
    Button add, sub, mul, div, clear;
    public AWTCalculator2() {
        setTitle("Vertical AWT Calculator");
        setSize(300, 250);
        setLayout(new GridLayout(6,1,5,5));
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
        tf1 = new TextField();
        add(tf1);
        tf2 = new TextField();
        add(tf2);
        tfResult = new TextField();
        tfResult.setEditable(false);
        add(tfResult);
        Panel p = new Panel();
        p.setLayout(new GridLayout(1,5,5,5));
        add = new Button("+");
        sub = new Button("-");
        mul = new Button("*");
        div = new Button("/");
        clear = new Button("C");
        p.add(add);
        p.add(sub);
        p.add(mul);
        p.add(div);
        p.add(clear);
        add(p);
        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        clear.addActionListener(this);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clear) {
            tf1.setText("");
            tf2.setText("");
            tfResult.setText("");
            return;
        }
        try {
            double num1 = Double.parseDouble(tf1.getText());
            double num2 = Double.parseDouble(tf2.getText());
            double result = 0;
            if (e.getSource() == add)
                result = num1 + num2;
            else if (e.getSource() == sub)
                result = num1 - num2;
            else if (e.getSource() == mul)
                result = num1 * num2;
            else if (e.getSource() == div) {
                if (num2 == 0) {
                    tfResult.setText("Division by zero");
                    return;
                }
                result = num1 / num2;
            }
            tfResult.setText(String.valueOf(result));
        } catch (NumberFormatException ex) {
            tfResult.setText("Invalid Input");
        }
    }
    public static void main(String[] args) {
        new AWTCalculator2();
    }
}