package Qlock.Pattern;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

public class CsvParser {

    public Lexicon getLexiconFromFile(File file, int gridColumnCount) throws IOException {
        Lexicon lexicon;
        FileSegment segment = getFileSegment(file, new Coordinate(3, 1), new Coordinate(4, 1));
        lexicon = new Lexicon(segment.segment(), gridColumnCount);
        return lexicon;
    }

    public String getContentOfField(File file, Coordinate coordinate) throws IOException {
        ArrayList<String[]> fileAsList = convertPatternFileToList(file);
        return fileAsList.get(coordinate.y())[coordinate.x()];
    }

    public FileSegment getGridFromFile(File file) throws IOException {
        return getFileSegment(file, new Coordinate(1, 1), new Coordinate(2, 1));
    }

    private FileSegment getFileSegment(File file, Coordinate infoStartField, Coordinate infoEndField) throws IOException {
        ArrayList<String[]> segment = new ArrayList<>();
        ArrayList<String[]> fileAsList = convertPatternFileToList(file);

        String[] segmentStart = fileAsList.get(infoStartField.y())[infoStartField.x()].split(",");
        int startRow = Integer.parseInt(segmentStart[1]);
        int startColumn = Integer.parseInt(segmentStart[0]);

        String[] segmentEnd = fileAsList.get(infoEndField.y())[infoEndField.x()].split(",");
        int endRow = Integer.parseInt(segmentEnd[1]);
        int endColumn = Integer.parseInt(segmentEnd[0]);

        for (int iRow = startRow; iRow <= endRow; iRow++) {
            String[] row = fileAsList.get(iRow);
            row = Arrays.copyOfRange(row, startColumn, endColumn + 1);
            segment.add(row);
        }
        return new FileSegment(segment);
    }

    private ArrayList<String[]> convertPatternFileToList(File file) throws IOException {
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
        }
    }
}
