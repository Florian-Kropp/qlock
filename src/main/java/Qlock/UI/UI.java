package Qlock.UI;

import Qlock.Pattern.Pattern;
import Qlock.Pattern.ClockWord;
import Qlock.Utils.Event;

import java.awt.*;
import java.util.ArrayList;

public class UI {

    public interface UiEventListener {
        void handleEvent(Event event);
    }

    private final QlockFrame frame;
    private final ClockView clockView;
    private final ConfigView configView;

    private final ArrayList<UiEventListener> listeners = new ArrayList<>();

    public UI() {
        frame = new QlockFrame(new Dimension(500, 500));
        clockView = new ClockView();
        clockView.addListener(this::notifyListeners);
        configView = new ConfigView();
        configView.addListener(this::notifyListeners);
    }

    public void showClockView(Pattern pattern) {
        frame.getContentPane().removeAll();
        frame.add(clockView);
        clockView.showView(pattern);
        frame.revalidate();
        frame.repaint();
    }

    public void showConfigView() {
        frame.getContentPane().removeAll();
        frame.add(configView);
        configView.showView();
        frame.revalidate();
        frame.repaint();
    }

    public void updateClockView(ClockWord[] activeWords) {
        clockView.update(activeWords);
    }

    public void notifyListeners(Event event) {
        for (UiEventListener listener : listeners) {
            listener.handleEvent(event);
        }
    }

    public void addListener(UiEventListener listener) {
        listeners.add(listener);
    }

    public void removeUIListener(UiEventListener listener) {
        listeners.remove(listener);
    }
}
