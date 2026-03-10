package Qlock.Pattern;

public class ClockWord {
    private final String word;
    private final ClockWordHelper helper;

    public ClockWord(String word) {
        this.word = word;
        this.helper = new ClockWordHelper();
        this.helper.setAlways();
    }

    public ClockWord(String word, int[] minutes, int[] hours) {
        this.word = word;
        helper = new ClockWordHelper();
        helper.setAll(minutes, hours);
    }
    public ClockWord(String word, int[] minutes, int hourInterval) {
        this.word = word;
        helper = new ClockWordHelper();
        helper.setMinutes(minutes);
        helper.setEveryXHours(hourInterval);
    }
    public ClockWord(String word, int[] minutes, Except hours) {
        this.word = word;
        helper = new ClockWordHelper();
        helper.setMinutes(minutes);
        helper.setAllHoursExcept(hours);
    }

    public ClockWord(String word, int minuteInterval, int[] hours) {
        this.word = word;
        helper = new ClockWordHelper();
        helper.setEveryXMinutes(minuteInterval);
        helper.setHours(hours);
    }
    public ClockWord(String word, int minuteInverval, int hourInterval) {
        this.word = word;
        helper = new ClockWordHelper();
        helper.setEveryXMinutes(minuteInverval);
        helper.setEveryXHours(hourInterval);
    }
    public ClockWord(String word, int minuteInterval, Except hours) {
        this.word = word;
        helper = new ClockWordHelper();
        helper.setEveryXMinutes(minuteInterval);
        helper.setAllHoursExcept(hours);
    }

    public ClockWord(String word, Except minutes, int[] hours) {
        this.word = word;
        helper = new ClockWordHelper();
        helper.setAllMinutesExcept(minutes);
        helper.setHours(hours);
    }
    public ClockWord(String word, Except minutes, int hourInterval) {
        this.word = word;
        helper = new ClockWordHelper();
        helper.setAllMinutesExcept(minutes);
        helper.setEveryXHours(hourInterval);
    }
    public ClockWord(String word, Except minutes, Except hours) {
        this.word = word;
        helper = new ClockWordHelper();
        helper.setAllMinutesExcept(minutes);
        helper.setAllHoursExcept(hours);
    }

    public String getWord() {
        return word;
    }

    public ClockWordHelper getHelper() {
        return helper;
    }
}