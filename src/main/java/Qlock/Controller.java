package Qlock;

import Qlock.Clock.Clock;
import Qlock.Pattern.ClockWord;
import Qlock.Pattern.PatternManager;
import Qlock.UI.UI;
import Qlock.Utils.Event;

public class Controller {
    private PatternManager patternManager;
    private UI ui;
    private Clock clock;

    public void init() {
        patternManager = new PatternManager();
        ui = new UI();
        ui.showClockView(patternManager.getCurrentPattern());
        ui.addListener(this::handleUIEvent);

        clock = new Clock(patternManager.getCurrentPattern().getType());
        clock.addListener(this::onUpdate);
        clock.startClock();
    }

    private void handleUIEvent(Event event) {
        if (event.action().equals("VIEW_CONFIG")) {
            ui.showConfigView();
            clock.stopClock();
        }
        else if (event.action().equals("VIEW_CLOCK")) {
            ui.showClockView(patternManager.getCurrentPattern());
            clock.startClock();
        }
        else if (event.action().equals("SWITCH_PATTERN")) {
            if (patternManager.getCurrentPattern().getName().equals("Normal1")) {
                patternManager.setCurrentPattern(patternManager.getPattern("Advanced1"));
            } else {
                patternManager.setCurrentPattern(patternManager.getPattern("Normal1"));
            }
            ui.showClockView(patternManager.getCurrentPattern());
            clock.setPatternType(patternManager.getCurrentPattern().getType());
            clock.startClock();
        }
    }

    //todo eventuell Event Objekt integrieren und umbenennen in handleClockEvent oder so
    private void onUpdate(ClockWord[] activeWords) {
        ui.updateClockView(activeWords);
    }
}
