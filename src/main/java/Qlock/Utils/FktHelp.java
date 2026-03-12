package Qlock.Utils;

import java.util.ArrayList;
import java.util.Arrays;

public class FktHelp {

    public static boolean isIntInArray(int[] arr, int num) {
        for (int i : arr) {
            if (i == num) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList<String[]> convertArrayToList(String[] arr, int columnCount) {
        ArrayList<String[]> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i += columnCount) {
            int end = Math.min(i + columnCount, arr.length);
            String[] row = Arrays.copyOfRange(arr, i, end);
            list.add(row);
        }
        return list;
    }

    public static String[] convertListToArray(ArrayList<String[]> list) {
        if (list.isEmpty()) return new String[0];
        int columns = list.get(0).length;
        int totalLength = list.size() * columns;
        String[] flatArray = new String[totalLength];
        for (int i = 0; i < list.size(); i++) {
            System.arraycopy(list.get(i), 0, flatArray, i * columns, columns);
        }
        return flatArray;
    }

    public static String convertArrayToString(int[] arr) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            result.append(arr[i]);
            if (i < arr.length - 1) {
                result.append(",");
            }
        }
        return result.toString();
    }

    public static String convertArrayToString(String[] arr) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            result.append(arr[i]);
            if (i < arr.length - 1) {
                result.append(",");
            }
        }
        return result.toString();
    }
}
