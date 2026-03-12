package Qlock.Pattern.Utils;

import static Qlock.Utils.FktHelp.*;

public class Rule {

    private int[] minutes;
    private int[] hours;

    public Rule(int[] minutes, int[] hours) {
        this.minutes = minutes;
        this.hours = hours;
    }

    public boolean search(int minute, int hour) {
        return isIntInArray(minutes, minute) && isIntInArray(hours, hour);
    }

    public void setMinutes(int[] minutes) {
        this.minutes = minutes;
    }

    public void setHours(int[] hours) {
        this.hours = hours;
    }

    public int[][] getRule() {
        return new int[][] {minutes, hours};
    }

    public String getRuleAsString() {
        return convertArrayToString(minutes) + "|" + convertArrayToString(hours);
    }
}
