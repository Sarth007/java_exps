import java.awt.*;
import java.awt.event.*;

public class mouselistener extends Frame implements MouseListener {

    Label l;

    mouselistener() {

        addMouseListener(this);

        l = new Label();
        l.setBounds(20, 50, 200, 30);

        add(l);

        setBackground(Color.WHITE);

        setSize(400, 300);
        setLayout(null);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
    }

    public void mouseClicked(MouseEvent e) {

        l.setText("Mouse Clicked");
        setBackground(Color.RED);
    }

    public void mouseEntered(MouseEvent e) {

        l.setText("Mouse Entered");
        setBackground(Color.GREEN);
    }

    public void mouseExited(MouseEvent e) {

        l.setText("Mouse Exited");
        setBackground(Color.GRAY);
    }

    public void mousePressed(MouseEvent e) {

        l.setText("Mouse Pressed");
        setBackground(Color.YELLOW);
    }

    public void mouseReleased(MouseEvent e) {

        l.setText("Mouse Released");
        setBackground(Color.CYAN);
    }

    public static void main(String[] args) {

        new mouselistener();
    }
}