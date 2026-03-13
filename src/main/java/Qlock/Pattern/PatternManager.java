package Qlock.Pattern;

import Qlock.Pattern.Utils.PatternExport;
import Qlock.Settings;

import static Qlock.Pattern.Defaults.Normal.*;
import static Qlock.Pattern.Defaults.Advanced.*;
import static Qlock.Pattern.Utils.CsvParser.*;

import java.io.File;
import java.util.ArrayList;

public class PatternManager {

    private final ArrayList<Pattern> patternList;

    private Pattern currentPattern;

    public PatternManager() {
        patternList = new ArrayList<>();
        initManager();
        currentPattern = getPattern("Advanced1");
    }

    private void initManager() {
        patternList.add(searchForNormalPattern());
        patternList.add(searchForAdvancedPattern());
    }

    private void safePatterns() {
        for (Pattern pattern : patternList) {
            safePattern(pattern);
        }
    }

    public void setCurrentPattern(Pattern pattern) {
        currentPattern = pattern;
    }

    public Pattern getPattern(String name) {
        for (Pattern pattern : patternList) {
            if (pattern.getName().equals(name)) {
                return pattern;
            }
        }
        return null;
    }

    private Pattern searchForNormalPattern() {
        File fGrid = new File(Settings.get("NORMAL_DIR") + File.separator + "Normal1Grid.csv");
        File fLexicon = new File(Settings.get("NORMAL_DIR") + File.separator + "Normal1Lexicon.csv");
        File fType = new File(Settings.get("NORMAL_DIR") + File.separator + "NormalType.csv");
        if (!doPatternFilesExist(fGrid, fLexicon, fType)) {
            System.out.println("Normal1 Pattern wurde nicht gefunden. Normal1 Pattern wird erstellt.");
            Pattern normal = createNormal();
            safePattern(normal);
            return normal;
        }
        PatternType type = getTypeFromFile(fType);
        FileSegment grid = new FileSegment(convertFileToList(fGrid));
        return new Pattern("Normal1", type, getLexiconFromFile(fLexicon, grid.getColumnCount(), type), grid);
    }

    private Pattern searchForAdvancedPattern() {
        File fGrid = new File(Settings.get("ADVANCED_DIR") + File.separator + "Advanced1Grid.csv");
        File fLexicon = new File(Settings.get("ADVANCED_DIR") + File.separator + "Advanced1Lexicon.csv");
        File fType = new File(Settings.get("ADVANCED_DIR") + File.separator + "AdvancedType.csv");
        if (!doPatternFilesExist(fGrid, fLexicon, fType)) {
            System.out.println("Advanced1 Pattern wurde nicht gefunden. Advanced1 Pattern wird erstellt.");
            Pattern advanced = createAdvanced();
            safePattern(advanced);
            return advanced;
        }
        PatternType type = getTypeFromFile(fType);
        FileSegment grid = new FileSegment(convertFileToList(fGrid));
        return new Pattern("Advanced1", type, getLexiconFromFile(fLexicon, grid.getColumnCount(), type), grid);
    }

    private boolean doPatternFilesExist(File grid, File lexicon, File type) {
        return (grid.exists() && lexicon.exists() && type.exists());
    }

    private void safePattern(Pattern pattern) {
        PatternExport export = new PatternExport();
        export.exportPattern(pattern);
    }


    public Pattern getCurrentPattern() {
        return currentPattern;
    }
}
