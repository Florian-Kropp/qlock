package Qlock.Pattern;

import java.util.HashMap;

public interface PatternType {
    String getName();
    ClockWord[] getWords();

    HashMap<String, PatternType> REGISTRY = new HashMap<>();

    static void register(PatternType type) {
        REGISTRY.put(type.getName(), type);
    }

    static PatternType fromName(String name) {
        return REGISTRY.get(name.toUpperCase());
    }

    PatternType NORMAL = create("NORMAL", new ClockWord[]{
    });

    PatternType ADVANCED = create("ADVANCED", new ClockWord[]{
            new ClockWord("ES"),
            new ClockWord("IST"),
            new ClockWord("UHR"),
            //starting x > 20 && except x / 10 new Pattern.ClockWord("M_UND"),
            new ClockWord("M_UND", new int[]{
                    21,22,23,24,25,26,27,28,29,31,32,33,34,35,36,37,38,39,
                    41,42,43,44,45,46,47,48,49,51,52,53,54,55,56,57,58,59
            }, 1),
            new ClockWord("S_UND", 1, new int[]{21,22,23}),
            new ClockWord("M_EIN", new int[]{21,31,41,51}, 1),
            new ClockWord("S_EIN", 1, new int[]{121}),
            new ClockWord("M_EINS", new int[]{1}, 1),
            new ClockWord("M_ZWEI", new int[]{2,22,32,42,52}, 1),
            new ClockWord("S_ZWEI", 1,new int[]{2,22}),
            new ClockWord("M_DREI", new int[]{3,13,23,33,43,53}, 1),
            new ClockWord("S_DREI", 1, new int[]{3,13,23}),
            new ClockWord("M_VIER", new int[]{4,14,24,34,44,54}, 1),
            new ClockWord("S_VIER", 1, new int[]{4,14}),
            new ClockWord("M_FUENF", new int[]{5,15,25,35,45,55}, 1),
            new ClockWord("S_FUENF", 1, new int[]{5,15}),
            new ClockWord("M_SECHS", new int[]{6,16,26,36,46,56}, 1),
            new ClockWord("S_SECHS", 1, new int[]{6,16}),
            new ClockWord("M_SIEB", new int[]{17}, 1),
            new ClockWord("M_SIEBEN", new int[]{7,27,37,47,57}, 1),
            new ClockWord("S_SIEBEN", 1, new int[]{7,17}),
            new ClockWord("M_ACHT", new int[]{8,18,28,38,48,58}, 1),
            new ClockWord("S_ACHT", 1, new int[]{8,18}),
            new ClockWord("M_NEUN", new int[]{9,19,29,39,49,59}, 1),
            new ClockWord("S_NEUN", 1, new int[]{9,19}),
            new ClockWord("M_ZEHN", new int[]{10,13,14,15,16,17,18,19}, 1),
            new ClockWord("S_ZEHN", 1, new int[]{10,13,14,15,16,17,18,19}),
            new ClockWord("M_ELF", new int[]{11}, 1),
            new ClockWord("S_ELF", 1, new int[]{11}),
            new ClockWord("M_ZWOELF", new int[]{12}, 1),
            new ClockWord("S_ZWOELF", 1, new int[]{12}),
            new ClockWord("M10_ZWAN", new int[]{20,21,22,23,24,25,26,27,28,29}, 1),
            new ClockWord("M10_DREI", new int[]{30,31,32,33,34,35,36,37,38,39}, 1),
            new ClockWord("M10_VIER", new int[]{40,41,42,43,44,45,46,47,48,49}, 1),
            new ClockWord("M10_FUENF", new int[]{50,51,52,53,54,55,56,57,58,59}, 1),
            new ClockWord("M_SSIG", new int[]{30,31,32,33,34,35,36,37,38,39}, 1),
            new ClockWord("M_ZIG", new int[]{20,21,22,23,24,25,26,27,28,29,40,41,42,43,44,45,46,47,48,49,50,51,52,53,54,55,56,57,58,59}, 1),
            new ClockWord("S_ZWANZIG", 1, new int[]{20,21,22,23})
    });

    static PatternType create(String name, ClockWord[] words) {
        PatternType type = new PatternType() {
            @Override public String getName() {return name;}
            @Override public ClockWord[] getWords() {return words;}
        };
        register(type);
        return type;
    }
}
