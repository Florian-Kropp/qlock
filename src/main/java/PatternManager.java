import java.io.File;
import java.io.IOException;

public class PatternManager {

    private Pattern currentPattern;

    public void loadPattern(File file) {
        CsvParser parser = new CsvParser();
        try {
            FileSegment grid = parser.getGridFromFile(file);
            Lexicon lexicon = parser.getLexiconFromFile(file, grid.getColumnCount());
            PatternType patternType = PatternType.fromName(parser.getContentOfField(file, new Coordinate(0, 1)));
            currentPattern = new Pattern(grid, lexicon, patternType);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Pattern getCurrentPattern() {
        return currentPattern;
    }
}
