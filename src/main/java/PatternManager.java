import java.io.File;
import java.io.IOException;

public class PatternManager {

    private Pattern currentPattern;

    public void loadPattern(File file) {
        CsvParser parser = new CsvParser();
        try {
            currentPattern = new Pattern(parser.getGridFromFile(file), parser.getLexiconFromFile(file));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Pattern getCurrentPattern() {
        return currentPattern;
    }
}
