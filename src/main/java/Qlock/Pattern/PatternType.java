package Qlock.Pattern;

public class PatternType {
    private final String name;
    private final ClockWord[] words;

    public PatternType(String name, ClockWord[] words) {
        this.name = name;
        this.words = words;
    }

    public String getName() { return name; }
    public ClockWord[] getWords() { return words; }
}
