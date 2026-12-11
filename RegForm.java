import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class RegForm extends JFrame implements ActionListener {
    JTextField tName;
    JRadioButton rMale, rFemale;
    JCheckBox cRead, cCode;
    JButton bSubmit;

    RegForm() {
        setTitle("Registration Form");
        setLayout(new FlowLayout());

        add(new JLabel("Name:"));
        tName = new JTextField(15);
        add(tName);

        rMale = new JRadioButton("Male");
        rFemale = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rMale); bg.add(rFemale);
        add(rMale); add(rFemale);

        cRead = new JCheckBox("Reading");
        cCode = new JCheckBox("Coding");
        add(cRead); add(cCode);

        bSubmit = new JButton("Submit");
        bSubmit.addActionListener(this);
        add(bSubmit);

        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String gender = rMale.isSelected() ? "Male" : "Female";
        String hobbies = (cRead.isSelected() ? "Reading " : "") + (cCode.isSelected() ? "Coding" : "");
        JOptionPane.showMessageDialog(this, "Name: " + tName.getText() + "\nGender: " + gender + "\nHobbies: " + hobbies);
    }

    public static void main(String[] args) {
        new RegForm();
    }
}
