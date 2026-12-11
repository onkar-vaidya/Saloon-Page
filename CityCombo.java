import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class CityCombo extends JFrame implements ActionListener {
    JComboBox<String> cb;
    JButton b;
    JLabel lbl;

    CityCombo() {
        setTitle("City Selector");
        setLayout(new FlowLayout());

        String[] cities = {"Pune", "Mumbai", "Nashik", "Nagpur", "Delhi"};
        cb = new JComboBox<>(cities);
        b = new JButton("Show");
        lbl = new JLabel("Selected: None");

        b.addActionListener(this);
        add(cb); add(b); add(lbl);

        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        lbl.setText("Selected: " + cb.getSelectedItem());
    }

    public static void main(String[] args) {
        new CityCombo();
    }
}
