import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class LoginForm extends JFrame implements ActionListener {
    JTextField tUser;
    JPasswordField tPass;
    JButton bLogin;

    LoginForm() {
        setTitle("Login Form");
        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("Username:"));
        tUser = new JTextField();
        add(tUser);

        add(new JLabel("Password:"));
        tPass = new JPasswordField();
        add(tPass);

        bLogin = new JButton("Login");
        bLogin.addActionListener(this);
        add(bLogin);

        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String u = tUser.getText();
        String p = new String(tPass.getPassword());
        if (u.equals("admin") && p.equals("1234"))
            JOptionPane.showMessageDialog(this, "Login Successful");
        else
            JOptionPane.showMessageDialog(this, "Invalid Login");
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}
