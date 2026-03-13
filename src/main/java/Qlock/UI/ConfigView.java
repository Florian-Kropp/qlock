package Qlock.UI;

import Qlock.Utils.Event;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ConfigView extends JPanel {

    public interface ConfigViewEventListener {
        void handleEvent(Event event);
    }

    private final ArrayList<ConfigViewEventListener> listeners = new ArrayList<>();
    private final JPanel panelTop;
    private final JPanel panelCenter;

    public ConfigView() {
        super();
        setLayout(new BorderLayout());
        panelTop = new JPanel();
        JButton buttonBack = new JButton("<- Back");
        panelTop.add(buttonBack);
        panelCenter = new JPanel();

        add(panelTop, BorderLayout.NORTH);
        add(panelCenter, BorderLayout.CENTER);
        buttonBack.addActionListener(e -> {
            notifyListeners(new Event("VIEW_CLOCK"));
        });
    }

    public void showView() {
        panelCenter.removeAll();
        JButton buttonSwitch = new JButton("Switch Pattern");
        buttonSwitch.addActionListener(e -> {
            notifyListeners(new Event("SWITCH_PATTERN"));
        });
        panelCenter.add(buttonSwitch);
    }

    private void notifyListeners(Event event) {
        for (ConfigViewEventListener listener : listeners) {
            listener.handleEvent(event);
        }
    }

    public void addListener(ConfigViewEventListener listener) {
        listeners.add(listener);
    }
}
