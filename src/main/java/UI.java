import javax.swing.*;
import java.awt.*;

public class UI {

    private final QlockFrame frame;
    private CharLabel[] allLabels;

    public UI() {
        frame = new QlockFrame(new Dimension(500, 500));
    }

    public void showPattern(Pattern pattern) {
        frame.getContentPane().removeAll();

        JPanel panelCenter = new JPanel();
        panelCenter.setLayout(new GridLayout(pattern.getGrid().getRowCount(), pattern.getGrid().getColumnCount()));
        panelCenter.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        buildLabels(panelCenter, pattern.getGrid().getSegmentAsArray());
        frame.add(panelCenter, BorderLayout.CENTER);
    }

    private void buildLabels(JPanel panelCenter, String[] grid) {
        allLabels = new CharLabel[grid.length];
        CharLabel label;
        for (int i = 0; i < grid.length; i++) {
            label = new CharLabel(grid[i]);
            panelCenter.add(label);
            allLabels[i] = label;
        }
    }

    public void activateLabels() {

    }

    public void deactivateAllLabels() {
        for (CharLabel label : allLabels) {
            label.setState(false);
        }
    }
}
