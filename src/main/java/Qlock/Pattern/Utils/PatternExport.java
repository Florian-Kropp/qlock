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

    private String path;

    public void exportPattern(Pattern pattern) {
        path = Settings.FILES_PATH + pattern.getType().getName();
        File dir = new File(path);
        if (dir.mkdir()) {
            System.out.println("Erfolgreich Ordner " + pattern.getType().getName() + " erstellt.");
        }
        exportType(pattern.getType());
        exportGrid(pattern.getGrid(), pattern.getName());
        exportLexicon(pattern.getLexicon(), pattern.getName());
    }

    public void exportType(PatternType type) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(path + File.separator + type.getName() + "Type.csv"))) {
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
    }

    public void exportGrid(FileSegment grid, String name) {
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
    }

    public void exportLexicon(Lexicon lexicon, String name) {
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
    }


}
