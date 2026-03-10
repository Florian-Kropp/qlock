package Qlock.UI;

import javax.swing.*;
import java.awt.*;

public class QlockFrame extends JFrame {

    public QlockFrame(Dimension dimension) {
        super();
        setSize(dimension.width, dimension.height);
        setLocationRelativeTo(null);
        setTitle("Qlock");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setVisible(true);
    }

}
