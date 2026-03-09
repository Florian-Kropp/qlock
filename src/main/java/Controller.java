import java.awt.*;
import java.io.File;

public class Controller {
    private PatternManager patternManager;
    private UI ui;

    private String DEFAULT_PATTERN_PATH = "C:/Users/kroppf/IdeaProjects/qLockv2/Pattern.csv";

    public void init() {
        patternManager = new PatternManager();
        patternManager.loadPattern(new File(DEFAULT_PATTERN_PATH));
        ui = new UI();
        ui.showPattern(patternManager.getCurrentPattern());


        Clock qlock = new Clock(patternManager.getCurrentPattern().getType());
        qlock.addClockUpdateListener(this::onUpdate);
        qlock.startClock();
    }

    private void onUpdate(ClockWord[] activeWords) {
        ui.updateUI(activeWords);
    }

}
