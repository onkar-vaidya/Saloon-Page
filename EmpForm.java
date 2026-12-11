import java.awt.*;
import java.awt.event.*;

class EmpForm extends Frame implements ActionListener {
    TextField t1, t2, t3;
    Button b;

    EmpForm() {
        setTitle("Employee Input");
        setLayout(new GridLayout(4, 2, 5, 5));

        add(new Label("EmpNo:")); t1 = new TextField(); add(t1);
        add(new Label("Sname:")); t2 = new TextField(); add(t2);
        add(new Label("Salary:")); t3 = new TextField(); add(t3);

        b = new Button("Submit");
        b.addActionListener(this);
        add(b);

        setSize(300, 180);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        Frame f2 = new Frame("Employee Details");
        f2.setLayout(new GridLayout(3, 1));
        f2.add(new Label("EmpNo: " + t1.getText()));
        f2.add(new Label("Sname: " + t2.getText()));
        f2.add(new Label("Salary: " + t3.getText()));
        f2.setSize(280, 150);
        f2.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { f2.dispose(); }
        });
        f2.setVisible(true);
    }

    public static void main(String[] args) {
        new EmpForm();
    }
}
