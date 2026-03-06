import javax.swing.*;
import java.awt.event.*;
public class MenuBarExample extends JFrame implements ActionListener{
    JMenuItem open, exit;
    MenuBarExample(){
        JMenuBar mb = new JMenuBar();
        JMenu file = new JMenu("File");
        open = new JMenuItem("Open");
        exit = new JMenuItem("Exit");
        open.addActionListener(this);
        exit.addActionListener(this);
        file.add(open);
        file.add(exit);
        mb.add(file);
        setJMenuBar(mb);
        setTitle("MenuBar Example");
        setSize(400,300);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==open){
            JOptionPane.showMessageDialog(this,"Open Selected");
        }
        if(e.getSource()==exit){
            System.exit(0);
        }
    }
    public static void main(String[] args){
        new MenuBarExample();
    }
}