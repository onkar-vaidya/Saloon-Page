import java.awt.*;
import java.awt.event.*;

class ClickCounter extends Frame implements ActionListener {
    int count = 0;
    Label lbl;
    Button btn;

    ClickCounter() {
        setLayout(new FlowLayout());
        lbl = new Label("Clicks: 0      ");
        btn = new Button("Click Me");
        btn.addActionListener(this);
        add(btn); add(lbl);

        setSize(250, 150);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        count++;
        lbl.setText("Clicks: " + count);
    }

    public static void main(String[] args) {
        new ClickCounter();
    }
}
