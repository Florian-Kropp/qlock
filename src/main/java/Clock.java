import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Clock {

    private final List<ClockUpdateListener> listeners = new ArrayList<>();

    public void startClock() {
        final TimeUnit TIMEUNIT = TimeUnit.SECONDS;
        final int PERIOD = 1;

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        Runnable clock = () -> {
            Integer[] time = getTime();
            if (time[0] > 20) {
                time[1]+=1;
            }
            ArrayList<ClockWord> activeWords = ClockWord.getEnumsByMinute(time[0]);
            activeWords.addAll(List.of(ClockWord.ES_IST, ClockWord.getEnumByHour(time[1])));

            for (ClockUpdateListener listener : listeners) {
                listener.onUpdate(activeWords);
            }
        };
        scheduler.scheduleAtFixedRate(clock, 0, PERIOD, TIMEUNIT);
    }

    private Integer[] getTime() {
        LocalTime time = LocalTime.now();
        return new Integer[] {time.getMinute(), time.getHour()};
    }

    public void addClockUpdateListener(ClockUpdateListener listener) {
        listeners.add(listener);
    }
}
