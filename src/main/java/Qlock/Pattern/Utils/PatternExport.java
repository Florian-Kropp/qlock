package Qlock.Pattern.Utils;

import Qlock.Pattern.*;
import Qlock.Settings;
import static Qlock.Utils.FktHelp.convertArrayToString;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class PatternExport {

    private final String path;
    private final String name;

    public PatternExport(String name) {
        this.name = name;
        path = Settings.FILES_PATH + this.name;
        File dir = new File(path);
        if (dir.mkdir()) {
            System.out.println("Erfolgreich Ordner " + name + "erstellt.");
        }
    }

    public void exportPattern(Pattern pattern) {
        exportType(pattern.getType());
        exportGrid(pattern.getGrid());
        exportLexicon(pattern.getLexicon());
    }

    public void exportType(PatternType type) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(path + File.separator + name + "Type.csv"))) {
            for (ClockWord word : type.getWords()) {
                bufferedWriter.write(word.getWord() + ";");
                RuleSet rules = word.getRuleSet();
                for (Rule rule : rules.getRules()) {
                    bufferedWriter.write(rule.getRuleAsString() + ";");
                }
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Erfolgreich FallbackType erstellt.");
    }

    public void exportGrid(FileSegment grid) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(path + File.separator + name + "Grid.csv"))) {
           for (String[] line : grid.getSegment()) {
               for (String string : line) {
                   bufferedWriter.write(string + ";");
               }
               bufferedWriter.newLine();
           }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Erfolgreich FallbackGrid erstellt.");
    }

    public void exportLexicon(Lexicon lexicon) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(path + File.separator + name + "Lexicon.csv"))) {
            HashMap<ClockWord, int[]> lexiconMap  = lexicon.getLexiconAsMap();
            for (Map.Entry<ClockWord, int[]> entry : lexiconMap.entrySet()) {
                String[] info = lexicon.getInfoByIndices(entry.getValue());
                String word = entry.getKey().getWord();
                bufferedWriter.write(word + ";" + convertArrayToString(info) + ";");
                bufferedWriter.newLine();
            };
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Erfolgreich FallbackLexicon erstellt.");
    }


}
