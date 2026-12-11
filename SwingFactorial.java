import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class SwingFactorial extends JFrame implements ActionListener {
    JTextField t1, t2;
    JButton b;

    SwingFactorial() {
        setTitle("Factorial");
        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("Number:")); t1 = new JTextField(); add(t1);
        add(new JLabel("Factorial:")); t2 = new JTextField(); add(t2);

        b = new JButton("Calculate");
        b.addActionListener(this);
        add(b);

        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int n = Integer.parseInt(t1.getText());
        long f = 1;
        for (int i = 1; i <= n; i++) f *= i;
        t2.setText(String.valueOf(f));
    }

    public static void main(String[] args) {
        new SwingFactorial();
    }
}
