package Qlock.Pattern;

import java.util.ArrayList;
import java.util.HashMap;

public class Lexicon {

    private final HashMap<ClockWord, int[]> lexiconAsMap;
    private final int gridColumnCount;

    public Lexicon(ArrayList<String[]> lexiconAsList, int gridColumnCount) {
        this.gridColumnCount = gridColumnCount;
        this.lexiconAsMap = mapLexicon(lexiconAsList);
    }

    private HashMap<ClockWord, int[]> mapLexicon(ArrayList<String[]> lexiconAsList) {
        HashMap<ClockWord, int[]> map = new HashMap<>();
        int[] indices;
        String word;
        String[] info;
        for (int i = 0; i < lexiconAsList.size(); i++) {
            String[] row = lexiconAsList.get(i);
            word = row[0];
            info = row[1].split(",");
            indices = returnIndicesByInfo(info);
            map.put(PatternType.ADVANCED.getWords()[i], indices);
        }
        return map;
    }

    private int[] returnIndicesByInfo(String[] info) {
        int [] result;
        try {
            int rowDelay = 2;
            if (info[0].equals("H")) {
                String[] columns = info[1].split("-");
                int columnStart = Integer.parseInt(columns[0]);
                int columnEnd = Integer.parseInt(columns[1]);
                int columnCount = columnEnd - columnStart + 1;
                int row = Integer.parseInt(info[2]) - rowDelay;
                result = new int[columnCount];
                for (int i = 0; i < columnCount; i++) {
                    result[i] = (columnStart + i) + row * gridColumnCount;
                }
                return result;
            } else if (info[0].equals("V")) {
                int column = Integer.parseInt(info[1]);
                String[] rows = info[2].split("-");
                int rowStart = Integer.parseInt(rows[0]) - rowDelay;
                int rowEnd = Integer.parseInt(rows[1]) - rowDelay;
                int rowCount = rowEnd - rowStart + 1;
                result = new int[rowCount];
                for (int i = 0; i < rowCount; i++) {
                    result[i] = column + ((rowStart + i) * gridColumnCount);
                }
                return result;
            }
        }
        catch(NumberFormatException e) {
            System.out.println(info[1] + "is not a number");
        }
        return null;
    }

    public HashMap<ClockWord, int[]> getLexiconAsMap() {
        return lexiconAsMap;
    }

    public int[] getIndicesOfWord(ClockWord word) {
        return lexiconAsMap.get(word);
    }
}
