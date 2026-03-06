import javax.swing.*;
import java.awt.*;

public class QlockFrame extends JFrame {

    public QlockFrame(Dimension dimension) {
        super();
        this.setSize(dimension.width, dimension.height);
        this.setLocationRelativeTo(null);
        this.setTitle("Qlock");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
    }
}
