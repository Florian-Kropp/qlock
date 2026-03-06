import javax.swing.*;
import java.awt.*;

public class QlockFrame extends JFrame {

    private final JPanel panelCenter;

    public QlockFrame(int rowCount, int columnCount, int windowWidth, int windowHeight) {
        super();
        this.setSize(windowWidth, windowHeight);
        this.setLocationRelativeTo(null);
        this.setTitle("Qlock");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        panelCenter = new JPanel();
        panelCenter.setLayout(new GridLayout(rowCount, columnCount));
        panelCenter.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        this.add(panelCenter, BorderLayout.CENTER);
    }

    public JPanel getPanelCenter() {return panelCenter;}
}
