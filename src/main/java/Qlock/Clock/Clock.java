package Qlock.Clock;

import Qlock.Pattern.ClockWord;
import Qlock.Pattern.PatternType;
import Qlock.Pattern.Utils.RuleSet;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Clock {

    public interface ClockUpdateListener {
        void onUpdate(ClockWord[] activeWords);
    }

    private final List<ClockUpdateListener> listeners = new ArrayList<>();
    private PatternType patternType;
    private ScheduledExecutorService scheduler;

    public Clock(PatternType patternType) {
        this.patternType = patternType;
    }

    public void startClock() {
        final TimeUnit TIMEUNIT = TimeUnit.SECONDS;
        final int PERIOD = 5;

        scheduler = Executors.newSingleThreadScheduledExecutor();
        Runnable clock = () -> {
            Integer[] time = getTime();
            if (patternType.getName().equals("Normal")) {
                time[0] = (time[0] / 5) * 5;
            }
            ArrayList<ClockWord> activeWords = new ArrayList<>();
            for (ClockWord clockWord : patternType.getWords()) {
                RuleSet ruleSet = clockWord.getRuleSet();
                if (ruleSet.search(time[0], time[1])) {
                    System.out.println(clockWord.getWord() + " wird aktiviert.");
                    activeWords.add(clockWord);
                }
            }
            for (ClockUpdateListener listener : listeners) {
                listener.onUpdate(activeWords.toArray(new ClockWord[0]));
            }
        };
        scheduler.scheduleAtFixedRate(clock, 0, PERIOD, TIMEUNIT);
    }

    public void setPatternType(PatternType type) {
        patternType = type;
    }

    public void stopClock() {
        scheduler.shutdown();
    }

    private Integer[] getTime() {
        LocalTime time = LocalTime.now();
        return new Integer[] {time.getMinute(), time.getHour()};
    }

    public void addListener(ClockUpdateListener listener) {
        listeners.add(listener);
    }
}
