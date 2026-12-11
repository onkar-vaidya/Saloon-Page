import java.awt.*;
import java.awt.event.*;

class SYBCAFrame extends Frame {
    SYBCAFrame() {
        setTitle("SYBCA");
        setBackground(Color.BLUE);
        setSize(400, 300);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        new SYBCAFrame();
    }
}
