import java.util.ArrayList;
import java.util.HashMap;

public class Pattern {

    private final int rowCount;
    private final int columnCount;
    private final ArrayList<String[]> content;
    private final HashMap<ClockWord, int[]> lexicon;


    public Pattern(int rowCount, int columnCount, ArrayList<String[]> content, HashMap<ClockWord, int[]> lexicon) {
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.content = content;
        this.lexicon = lexicon;
    }

    public ArrayList<String[]> getContentArray() {
        return content;
    }

    public ArrayList<String[]> getContentArrayList() {
        ArrayList<String[]> result = new ArrayList<>();
        for (int iRow = 0; iRow < content.length; iRow+=rowCount) {
            String[] row = new String[rowCount];
            for (int iColumn = 0; iColumn < rowCount; iColumn++) {
                row[iColumn] = content[iRow + iColumn];
            }
            result.add(row);
        }
        return result;
    }

    public int getColumnCount() {
        return columnCount;
    }

    public int getRowCount() {
        return rowCount;
    }
}
