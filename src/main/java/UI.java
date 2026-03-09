import javax.swing.*;
import java.awt.*;

public class UI {

    private final QlockFrame frame;
    private CharLabel[] allLabels;
    private Pattern currentPattern;

    public UI() {
        frame = new QlockFrame(new Dimension(500, 500));
    }

    public void showPattern(Pattern pattern) {
        currentPattern = pattern;

        frame.getContentPane().removeAll();
        JPanel panelCenter = new JPanel();
        panelCenter.setLayout(new GridLayout(currentPattern.getGrid().getRowCount(), currentPattern.getGrid().getColumnCount()));
        panelCenter.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        buildLabels(panelCenter, currentPattern.getGrid().getSegmentAsArray());
        frame.add(panelCenter, BorderLayout.CENTER);
        frame.setVisible(true);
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

    //TO-DO: Eventuell lexicon aus der UI auslagern damit sie nur das grid vom pattern braucht?
    public void updateUI(ClockWord[] activeWords) {
        deactivateAllLabels();
        for (ClockWord word : activeWords) {
            int[] indizes = currentPattern.getLexicon().getIndicesOfWord(word);
            activateLabel(indizes);
        }
    }

    public void activateLabel(int[] indizes) {
        for (int i : indizes) {
            allLabels[i].setState(true);
        }
    }

    public void deactivateAllLabels() {
        for (CharLabel label : allLabels) {
            label.setState(false);
        }
    }
}
