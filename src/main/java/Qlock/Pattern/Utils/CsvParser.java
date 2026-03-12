package Qlock.Pattern.Utils;

import Qlock.Pattern.FileSegment;
import Qlock.Pattern.Lexicon;
import Qlock.Pattern.PatternType;
import Qlock.Pattern.ClockWord;

import java.io.*;
import java.util.ArrayList;

public class CsvParser {

    public static Lexicon getLexiconFromFile(File file, int gridColumnCount, PatternType type){
        FileSegment segment = new FileSegment(convertFileToList(file));
        return new Lexicon(segment.getSegment(), gridColumnCount, type);
    }

    public static PatternType getTypeFromFile(File file){
        ArrayList<String[]> lines = convertFileToList(file);
        ClockWord[] words = new ClockWord[lines.size()];
        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i);
            String wordText = parts[0];
            RuleSet ruleSet = new RuleSet();
            for (int j = 1; j < parts.length; j++) {
                if (parts[j].isEmpty()) continue;
                String[] ruleParts = parts[j].split("\\|");
                if (ruleParts.length == 2) {
                    int[] minutes = parseNumbers(ruleParts[0]);
                    int[] hours = parseNumbers(ruleParts[1]);
                    ruleSet.addRule(new Rule(minutes, hours));
                }
            }
            words[i] = new ClockWord(wordText, ruleSet);
        }
        return new PatternType(file.getName().replace("Type.csv", ""), words);
    }

    private static int[] parseNumbers(String numbers) {
        if (numbers.isEmpty()) return new int[0];
        String[] split = numbers.split(",");
        int[] result = new int[split.length];
        for (int i = 0; i < split.length; i++) {
            result[i] = Integer.parseInt(split[i].trim());
        }
        return result;
    }

    public static ArrayList<String[]> convertFileToList(File file) {
        ArrayList<String[]> result;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(file))) {
            result = new ArrayList<>();
            String cLine;
            String[] line;
            while ((cLine = bufferedReader.readLine()) != null) {
                line = cLine.split(";");
                result.add(line);
            }
            return result;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
