package Qlock.Pattern;

import Qlock.Settings;

import java.io.File;
import java.io.IOException;

public class PatternManager {

    private Pattern currentPattern;
    private PatternType currentType;

    public PatternManager() {
        File patternType = new File(Settings.get("DEFAULT_PATTERNTYPE"));
        if (!patternType.exists()) {
            patternType = new File(Settings.FILES_PATH + File.separator + "Normal_PatternType" + File.separator +  "Normal_PatternType.csv");
            if (!patternType.exists()) {

            }
        }
        loadPatternType(new File(Settings.get("DEFAULT_PATTERNTYPE")));
        loadPattern(new File(Settings.get("DEFAULT_PATTERN")));

    }

    private PatternType createNormalPatternType() {
        return PatternType.create("Normal", new ClockWord[]{
                new ClockWord("ES"),
                new ClockWord("IST"),
                new ClockWord("UHR", new int[]{0}, 1),
                new ClockWord("VIERTEL", new int[]{15, 45}, 1),
                new ClockWord("DREI", new int[]{45}, 1),
                new ClockWord("NACH", new int[]{5,10,15,20,35}, 1),
                new ClockWord("VOR", new int[]{25,40,45,50,55}, 1),
                new ClockWord("HALB", new int[]{25,30,35}, 1),
                new ClockWord("M_FUENF", new int[]{5,25,35,55}, 1),
                new ClockWord("M_ZEHN", new int[]{10, 50}, 1),
                new ClockWord("M_ZWANZIG", new int[]{20, 40}, 1),
                new ClockWord("S_EIN", new int[]{0}, new int[1]),
                new ClockWord("S_EINS", )

                });
    }

    public void loadPatternType(File file) {
        PatternType test = PatternType.create(FilenameUtils file.getName())
    }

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
