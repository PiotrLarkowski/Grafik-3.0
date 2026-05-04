
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    MainPanel gp;

    public KeyHandler(MainPanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_ESCAPE) {
            int exitChoose = JOptionPane.showConfirmDialog(null, "Czy chcesz zamknac aplikacje?",
                    "Zamkniecie", JOptionPane.YES_NO_OPTION);
            if (exitChoose == 0) {
                System.exit(0);
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
