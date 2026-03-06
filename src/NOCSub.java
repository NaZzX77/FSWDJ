import javax.swing.*;
import java.awt.event.*;

class NocDemo extends JFrame implements WindowListener {

    NocDemo() {
        setSize(400, 400);
        setTitle("WindowListener Demo");
        addWindowListener(this);
        setVisible(true);
    }

    public static void main(String[] args) {
        new NocDemo();
    }

    public void windowOpened(WindowEvent e) {}
    public void windowClosing(WindowEvent e) { System.exit(0); }
    public void windowClosed(WindowEvent e) {}
    public void windowIconified(WindowEvent e) {}
    public void windowDeiconified(WindowEvent e) {}
    public void windowActivated(WindowEvent e) {}
    public void windowDeactivated(WindowEvent e) {}
}