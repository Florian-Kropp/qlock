package Qlock.Pattern;

import Qlock.Pattern.Utils.PatternExport;
import Qlock.Settings;

import static Qlock.Pattern.Defaults.Normal.*;
import static Qlock.Pattern.Defaults.Advanced.*;
import static Qlock.Pattern.Utils.CsvParser.*;

import java.io.File;

public class PatternManager {

    private Pattern[] patternList;

    private Pattern currentPattern;

    public PatternManager() {
        initManager();
        loadPattern(new File(Settings.get("DEFAULT_DIR") + File.separator + "NormalGrid.csv"),
                new File(Settings.get("DEFAULT_DIR") + File.separator + "NormalLexicon.csv"),
                new File(Settings.get("DEFAULT_DIR") + File.separator + "NormalType.csv"));
    }

    public void loadPattern(File gridFile, File lexiconFile, File typeFile) {
        if (doPatternFilesExist(gridFile, lexiconFile, typeFile)) {
            FileSegment grid = new FileSegment(convertFileToList(gridFile));
            PatternType type = getTypeFromFile(typeFile);
            currentPattern = new Pattern(grid, getLexiconFromFile(lexiconFile,grid.getColumnCount() ,type), type);
            return;
        }
        System.out.println("Files wurden nicht gefunden. Suche nach Fallbacks startet.");
        currentPattern = searchForNormalPattern();

    }

    private void initManager() {
    }

    private Pattern searchForNormalPattern() {
        File fGrid = new File(Settings.get("NORMAL_DIR") + File.separator + "NormalGrid.csv");
        File fLexicon = new File(Settings.get("NORMAL_DIR") + File.separator + "NormalLexicon.csv");
        File fType = new File(Settings.get("NORMAL_DIR") + File.separator + "NormalType.csv");
        if (!doPatternFilesExist(fGrid, fLexicon, fType)) {
            System.out.println("Normal Pattern wurde nicht gefundne. Normal Pattern wird erstellt.");
            Pattern normal = createNormal();
            safePattern("Normal", normal);
            return normal;
        }
        PatternType type = getTypeFromFile(fType);
        FileSegment grid = new FileSegment(convertFileToList(fGrid));
        return new Pattern(grid, getLexiconFromFile(fLexicon, grid.getColumnCount(), type), type);
    }

    private Pattern searchForAdvancedPattern() {
        File fGrid = new File(Settings.get("ADVANCED_DIR") + File.separator + "AdvancedGrid.csv");
        File fLexicon = new File(Settings.get("ADVANCED_DIR") + File.separator + "AdvancedLexicon.csv");
        File fType = new File(Settings.get("ADVANCED_DIR") + File.separator + "AdvancedType.csv");
        if (!doPatternFilesExist(fGrid, fLexicon, fType)) {
            Pattern advanced = createAdvanced();
            safePattern("Advanced", advanced);
            return advanced;
        }
        PatternType type = getTypeFromFile(fType);
        FileSegment grid = new FileSegment(convertFileToList(fGrid));
        return new Pattern(grid, getLexiconFromFile(fLexicon, grid.getColumnCount(), type), type);
    }

    private boolean doPatternFilesExist(File grid, File lexicon, File type) {
        return (grid.exists() && lexicon.exists() && type.exists());
    }

    private void safePattern(String name, Pattern pattern) {
        PatternExport export = new PatternExport(name);
        export.exportPattern(pattern);
    }


    public Pattern getCurrentPattern() {
        return currentPattern;
    }
}
