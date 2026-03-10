package Qlock.Pattern;

import java.util.ArrayList;

public record FileSegment(ArrayList<String[]> segment) {

    public int getRowCount() {
        return segment.size();
    }

    public int getColumnCount() {
        return segment.get(0).length;
    }

    public String[] getSegmentAsArray() {
        String[] result = new String[segment.size() * getColumnCount()];
        for (int iRow = 0; iRow < segment.size(); iRow++) {
            String[] row = segment.get(iRow);
            for (int iColumn = 0; iColumn < row.length; iColumn++) {
                String cell = row[iColumn];
                result[(iRow * getColumnCount()) + iColumn] = cell;
            }
        }
        return result;
    }

}

