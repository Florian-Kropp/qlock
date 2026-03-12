package Qlock.Pattern;

import static Qlock.Utils.FktHelp.convertListToArray;

import java.util.ArrayList;

public class FileSegment {

    private final ArrayList<String[]> segment;

    public FileSegment(ArrayList<String[]> segment) {
        this.segment = segment;
    }

    public ArrayList<String[]> getSegment() {
        return segment;
    }

    public int getRowCount() {
        return segment.size();
    }

    public int getColumnCount() {
        return segment.get(0).length;
    }

    public String[] getSegmentAsArray() {
        return convertListToArray(segment);
    }
}

