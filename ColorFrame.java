import java.awt.*;
import java.awt.event.*;

class ColorFrame extends Frame implements ActionListener {
    Button r, g, b;

    ColorFrame() {
        setLayout(new FlowLayout());
        r = new Button("Red"); g = new Button("Green"); b = new Button("Blue");
        add(r); add(g); add(b);
        r.addActionListener(this);
        g.addActionListener(this);
        b.addActionListener(this);

        setSize(300, 200);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == r) setBackground(Color.RED);
        else if (e.getSource() == g) setBackground(Color.GREEN);
        else if (e.getSource() == b) setBackground(Color.BLUE);
    }

    public static void main(String[] args) {
        new ColorFrame();
    }
}
