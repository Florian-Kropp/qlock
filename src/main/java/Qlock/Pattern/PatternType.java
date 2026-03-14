package Qlock.Pattern;

import java.util.ArrayList;

public class PatternType {
    private final String name;
    private final ClockWord[] words;
    private ArrayList<Pattern> patterns;

    public PatternType(String name, ClockWord[] words) {
        patterns = new ArrayList<>();
        this.name = name;
        this.words = words;
    }

    public void addPattern(Pattern pattern) {
        patterns.add(pattern);
    }

    public String getName() { return name; }
    public ClockWord[] getWords() { return words; }

    public ArrayList<Pattern> getPatterns() {
        return patterns;
    }
}
