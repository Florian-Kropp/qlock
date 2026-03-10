package Qlock.UI;

import javax.swing.*;
import java.awt.*;

public class CharLabel extends JLabel {

    private static final Color COLOR_ON = Color.WHITE;
    private static final Color COLOR_OFF = Color.GRAY;

    public CharLabel(String text) {
        super(text, SwingConstants.CENTER);
        this.setOpaque(true);
        setState(false);
    }

    public void setState(Boolean state) {
        if (state) {
            this.setBackground(COLOR_ON);
        } else {
            this.setBackground(COLOR_OFF);
        }
    }

}
