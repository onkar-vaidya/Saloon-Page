import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class SwingArithmetics extends JFrame implements ActionListener {
    JTextField t1, t2, t3;
    JButton b1, b2, b3, b4, b5, b6;

    SwingArithmetics() {
        setTitle("Swing Arithmetics");
        setLayout(new GridLayout(6, 2, 5, 5));

        add(new JLabel("First Number"));
        t1 = new JTextField();
        add(t1);

        add(new JLabel("Second Number"));
        t2 = new JTextField();
        add(t2);

        add(new JLabel("Result"));
        t3 = new JTextField();
        add(t3);

        b1 = new JButton("+"); b2 = new JButton("-");
        b3 = new JButton("*"); b4 = new JButton("/");
        b5 = new JButton("%"); b6 = new JButton("CLEAR");

        JButton[] arr = {b1, b2, b3, b4, b5, b6};
        for (JButton b : arr) {
            b.addActionListener(this);
            add(b);
        }

        setSize(320, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b6) {
            t1.setText(""); t2.setText(""); t3.setText("");
            return;
        }
        double a = Double.parseDouble(t1.getText());
        double b = Double.parseDouble(t2.getText());
        double r = 0;
        if (e.getSource() == b1) r = a + b;
        else if (e.getSource() == b2) r = a - b;
        else if (e.getSource() == b3) r = a * b;
        else if (e.getSource() == b4) r = a / b;
        else if (e.getSource() == b5) r = a % b;
        t3.setText(String.valueOf(r));
    }

    public static void main(String[] args) {
        new SwingArithmetics();
    }
}
