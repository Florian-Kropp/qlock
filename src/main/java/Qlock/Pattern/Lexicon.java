package Qlock.Pattern;

import java.util.ArrayList;
import java.util.HashMap;

public class Lexicon {

    private final HashMap<ClockWord, int[]> lexiconAsMap;
    private final int gridColumnCount;
    private final PatternType type;

    public Lexicon(ArrayList<String[]> lexiconAsList, int gridColumnCount, PatternType type) {
        this.type = type;
        this.gridColumnCount = gridColumnCount;
        this.lexiconAsMap = mapLexicon(lexiconAsList);
    }

    private HashMap<ClockWord, int[]> mapLexicon(ArrayList<String[]> lexiconAsList) {
        HashMap<ClockWord, int[]> map = new HashMap<>();
        for (String[] row : lexiconAsList) {
            String wordName = row[0];
            String infoRaw = row[1];
            String[] info = infoRaw.split(",");
            int[] indices = getIndicesByInfo(info);
            ClockWord match = null;
            for (ClockWord clockWord : type.getWords()) {
                if (clockWord.getWord().equalsIgnoreCase(wordName)) {
                    match = clockWord;
                    break;
                }
            }
            if (match != null) {
                map.put(match, indices);
            } else {
                System.out.println("Wort: " + wordName + "konnte keinem Clockword vom Type zugeordnet werdne.");
            }
        }
        return map;
    }

    private int[] getIndicesByInfo(String[] info) {
        int [] result;
        try {
            if (info[0].equals("H")) {
                String[] columns = info[1].split("-");
                int columnStart = Integer.parseInt(columns[0]);
                int columnEnd = Integer.parseInt(columns[1]);
                int columnCount = columnEnd - columnStart + 1;
                int row = Integer.parseInt(info[2]);
                result = new int[columnCount];
                for (int i = 0; i < columnCount; i++) {
                    result[i] = (columnStart + i) + row * gridColumnCount;
                }
                return result;
            } else if (info[0].equals("V")) {
                int column = Integer.parseInt(info[1]);
                String[] rows = info[2].split("-");
                int rowStart = Integer.parseInt(rows[0]);
                int rowEnd = Integer.parseInt(rows[1]);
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

    public String[] getInfoByIndices(int[] indices) {
        int firstIndex = indices[0];
        int lastIndex = indices[indices.length - 1];
        int rowStart = firstIndex / gridColumnCount;
        int colStart = firstIndex % gridColumnCount;
        int rowEnd = lastIndex / gridColumnCount;
        int colEnd = lastIndex % gridColumnCount;
        if (rowStart == rowEnd) {
            return new String[] {
                    "H",
                    colStart + "-" + colEnd,
                    String.valueOf(rowStart)
            };
        }
        else if (colStart == colEnd) {
            return new String[] {
                    "V",
                    String.valueOf(colStart),
                    rowStart + "-" + rowEnd
            };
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
