package Qlock.UI;

import Qlock.Pattern.Pattern;
import Qlock.Pattern.ClockWord;
import Qlock.Utils.Event;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ClockView extends JPanel {

    public interface ClockViewEventListener {
        void handleEvent(Event event);
    }

    private final ArrayList<ClockViewEventListener> listeners = new ArrayList<>();

    private final JPanel panelTop;
    private final JPanel panelCenter;
    private CharLabel[] allLabels;
    private Pattern pattern;

    public ClockView() {
        super();
        setLayout(new BorderLayout());

        panelTop = new JPanel();
        JButton buttonPatternConfig = new JButton("Config");
        panelTop.add(buttonPatternConfig);

        panelCenter = new JPanel();
        panelCenter.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        add(panelTop, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);

        pattern = null;

        buttonPatternConfig.addActionListener(e -> {
            notifyListeners(new Event("VIEW_CONFIG"));
        });
    }

    public void addListener(ClockViewEventListener listener) {
        listeners.add(listener);
    }

    public void showView(Pattern pattern) {
        this.pattern = pattern;
        panelCenter.removeAll();
        panelCenter.setLayout(new GridLayout(pattern.getGrid().getRowCount(), pattern.getGrid().getColumnCount()));
        buildLabels(pattern.getGrid().getSegmentAsArray());
    }

    public void update(ClockWord[] activeWords) {
        deactivateAllLabels();
        for (ClockWord word : activeWords) {
            int[] indizes = pattern.getLexicon().getIndicesOfWord(word);
            activateLabels(indizes);
        }
    }

    private void notifyListeners(Event event) {
        for (ClockViewEventListener listener : listeners) {
            listener.handleEvent(event);
        }
    }

    private void buildLabels(String[] grid) {
        allLabels = new CharLabel[grid.length];
        CharLabel label;
        for (int i = 0; i < grid.length; i++) {
            label = new CharLabel(grid[i]);
            panelCenter.add(label);
            allLabels[i] = label;
        }
    }

    private void activateLabels(int[] indizes) {
        for (int i : indizes) {
            allLabels[i].setState(true);
        }
    }

    private void deactivateAllLabels() {
        for (CharLabel label : allLabels) {
            label.setState(false);
        }
    }
}
