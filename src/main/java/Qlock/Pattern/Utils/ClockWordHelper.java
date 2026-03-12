package Qlock.Pattern.Utils;

import Qlock.Utils.Except;
import static Qlock.Utils.FktHelp.isIntInArray;

import java.util.ArrayList;

public class ClockWordHelper {

    private ClockWordHelper(){}

    public static int[] getEveryXHours(int interval) {
        int[] result;
        if (24 % interval != 0) {
            throw new ArithmeticException("24 ist nicht durch " + interval + "teilbar.");
        } else {
            result = new int[24 / interval];
            for (int i = 0, index = 0; i < 24; i += interval, index++) {
                result[index] = i;
            }
        }
        return result;
    }

    public static int[] getEveryXHoursExcept(int interval, Except hours) {
        ArrayList<Integer> list;
        if (24 % interval != 0) {
            throw new ArithmeticException("24 ist nicht durch " + interval + "teilbar.");
        } else {
            list = new ArrayList<>();
            for (int i = 0, index = 0; i < 24; i+=interval, index++) {
                if (!isIntInArray(hours.values(), i)) {
                    list.add(i);
                }
            }
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

    public static int[] getEveryXMinutes(int interval) {
        int[] result;
        if (60 % interval != 0) {
            throw new ArithmeticException("60 ist nicht durch " + interval + "teilbar.");
        } else {
            result = new int[60/interval];
            for (int i = 0, index = 0; i < 60; i+=interval, index++) {
                result[index] = i;
            }
        }
        return result;
    }

    public static int[] getEveryXMinutesExcept(int interval, Except minutes) {
        ArrayList<Integer> list;
        if (60 % interval != 0) {
            throw new ArithmeticException("60 ist nicht durch " + interval + "teilbar.");
        } else {
            list = new ArrayList<>();
            for (int i = 0, index = 0; i < 60; i+=interval, index++) {
                if (!isIntInArray(minutes.values(), i)) {
                    list.add(i);
                }
            }
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

    public static int[] range(int start, int end) {
        int[] result = new int[end - start + 1];
        for (int i = 0; i < result.length; i++) {
            result[i] = start + i;
        }
        return result;
    }
}