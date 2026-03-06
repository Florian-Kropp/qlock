import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CsvParser {

    public CsvParser() {
    }

    public Pattern processCsv(File file) {
        ArrayList<String[]> content = new ArrayList<>();
        ArrayList<String[]> lexiconSection = new ArrayList<>();
        ArrayList<String[]> contentSection = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String lineString;
            String[] lineArray;
            boolean firstLine = true;
            while ((lineString = br.readLine()) != null) {
                lineArray = new String[lineString.length()];
                for (int i = 0; i < lineString.length(); i++) {
                    lineArray[i] = String.valueOf(lineString.charAt(i));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }




    }
}
