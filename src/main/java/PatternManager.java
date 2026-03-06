import java.util.HashMap;

public class PatternManager {


    private HashMap<Integer, Pattern> patternList;

    private Pattern currentPattern;

    private final Pattern DEFAULT_1 = new Pattern(11, 10, new String[]
            {
                    "E", "S", "K", "I", "S", "T", "A", "F", "Ü", "N", "F",
                    "Z", "E", "H", "N", "Z", "W", "A", "N", "Z", "I", "G",
                    "D", "R", "E", "I", "V", "I", "E", "R", "T", "E", "L",
                    "V", "O", "R", "F", "U", "N", "K", "N", "A", "C", "H",
                    "H", "A", "L", "B", "A", "E", "L", "F", "Ü", "N", "F",
                    "E", "I", "N", "S", "X", "A", "M", "Z", "W", "E", "I",
                    "D", "R", "E", "I", "P", "M", "J", "V", "I", "E", "R",
                    "S", "E", "C", "H", "S", "N", "L", "A", "C", "H", "T",
                    "S", "I", "E", "B", "E", "N", "Z", "W", "Ö", "L", "F",
                    "Z", "E", "H", "N", "E", "U", "N", "K", "U", "H", "R"
            });

    private final Pattern DEFAULT_2 = new Pattern(20, 20, new String[]
            {
                    "E", "S", "W", "L", "I", "S", "T", "V", "B", "F", "Ü", "N", "F", "O", "V", "O", "R", "C", "E", "W",
                    "Q", "Z", "X", "P", "Z", "W", "E", "I", "N", "S", "I", "E", "B", "E", "N", "Q", "W", "N", "J", "A",
                    "W", "P", "K", "L", "W", "D", "R", "E", "I", "E", "D", "U", "V", "K", "O", "S", "I", "J", "O", "H",
                    "R", "T", "B", "H", "Ö", "B", "T", "R", "A", "C", "S", "N", "I", "Q", "Ü", "T", "K", "Z", "T", "B",
                    "X", "T", "H", "A", "L", "B", "R", "T", "B", "H", "V", "W", "B", "Z", "S", "G", "A", "E", "Z", "A",
                    "Q", "I", "U", "C", "F", "X", "I", "E", "Z", "S", "X", "Ö", "N", "G", "N", "A", "C", "H", "U", "B",
                    "D", "F", "C", "H", "B", "O", "Ö", "L", "I", "U", "C", "V", "M", "P", "A", "V", "B", "N", "K", "V",
                    "C", "V", "Z", "T", "V", "I", "G", "F", "G", "N", "B", "V", "C", "X", "Y", "Ä", "N", "J", "M", "G",
                    "V", "U", "N", "D", "O", "M", "U", "K", "A", "Z", "W", "A", "N", "Z", "I", "G", "S", "U", "H", "R",
                    "B", "I", "L", "L", "N", "Z", "N", "F", "Y", "U", "T", "G", "A", "Q", "W", "E", "R", "T", "Z", "E",
                    "N", "U", "K", "L", "M", "W", "S", "Ü", "H", "J", "A", "S", "L", "V", "O", "P", "H", "J", "I", "R",
                    "M", "K", "J", "U", "Z", "E", "I", "N", "S", "E", "C", "H", "S", "I", "E", "B", "E", "N", "K", "T",
                    "O", "J", "D", "R", "E", "I", "D", "F", "I", "J", "H", "M", "Z", "E", "U", "I", "O", "E", "L", "F",
                    "K", "H", "R", "H", "H", "R", "Q", "P", "O", "V", "T", "Ö", "L", "R", "L", "Z", "H", "U", "J", "Z",
                    "L", "G", "A", "Z", "N", "Z", "C", "V", "F", "X", "C", "L", "H", "G", "I", "Q", "B", "N", "Q", "U",
                    "Ö", "T", "V", "B", "U", "I", "O", "U", "N", "D", "G", "V", "B", "J", "K", "A", "G", "N", "A", "I",
                    "U", "N", "Z", "W", "Ö", "L", "F", "A", "P", "T", "F", "C", "N", "M", "H", "D", "R", "E", "I", "O",
                    "Q", "L", "V", "F", "P", "J", "Ü", "Q", "A", "G", "M", "N", "ß", "Q", "R", "H", "L", "I", "L", "J",
                    "Ü", "K", "I", "Z", "W", "A", "N", "H", "J", "Z", "Q", "V", "I", "E", "R", "I", "B", "K", "Q", "Z",
                    "H", "J", "U", "B", "Z", "U", "F", "O", "K", "I", "Z", "I", "G", "K", "J", "U", "H", "R", "C", "J"
            });

    public PatternManager() {
        patternList = new HashMap<>();

        patternList.put(0, DEFAULT_1);
        patternList.put(1, DEFAULT_2);
    }

    public void setCurrentPattern(int index) {
        currentPattern = patternList.get(index);
    }

    public Pattern getCurrentPattern() {
        return currentPattern;
    }
}
