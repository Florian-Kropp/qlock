package Qlock.Pattern;

import Qlock.FktHelp;

import java.util.ArrayList;

public class ClockWordHelper {


    private ArrayList<ArrayList<int[]>> rules;
    private int currentRuleSet;
    private int[] minutes;
    private int[] hours;

    public ClockWordHelper() {
        rules = new ArrayList<>();
        currentRuleSet = 0;
    }

    public void newRuleSet() {
        rules.add(new ArrayList<>());
    }

    public void setCurrentRuleSet(int ruleSet) {
        currentRuleSet =
    }

    public void setAll(int[] minutes, int[] hours) {
        this.minutes = minutes;
        this.hours = hours;
    }



    public void setHours(int[] hours) {
        this.hours = hours;
    }

    public void setMinutes(int[] minutes) {
        this.minutes = minutes;
    }

    public void setAllMinutesExcept(Except minutes) {
        setEveryXMinutesExcept(1, minutes);
    }

    public void setAllHoursExcept(Except hours) {
        setEveryXHoursExcept(1, hours);
    }

    public void setAlways() {
        setEveryXHours(1);
        setEveryXMinutes(1);
    }

    public void setEveryXHours(int interval) {
        if (24 % interval != 0) {
            throw new ArithmeticException("24 ist nicht durch " + interval + "teilbar.");
        } else {
            hours = new int[24/interval];
            for (int i = 0, index = 0; i < 24; i+=interval, index++) {
                hours[index] = i;
            }
        }
    }

    public void setEveryXHoursExcept(int interval, Except hours) {
        if (24 % interval != 0) {
            throw new ArithmeticException("24 ist nicht durch " + interval + "teilbar.");
        } else {
            this.hours = new int[24/interval];
            for (int i = 0, index = 0; i < 24; i+=interval, index++) {
                if (!FktHelp.IsIntInArray(hours.values(), i)) {
                    this.hours[index] = i;
                }

            }
        }
    }

    public void setEveryXMinutes(int interval) {
        if (60 % interval != 0) {
            throw new ArithmeticException("60 ist nicht durch " + interval + "teilbar.");
        } else {
            minutes = new int[60/interval];
            for (int i = 0, index = 0; i < 60; i+=interval, index++) {
                minutes[index] = i;
            }
        }
    }

    public void setEveryXMinutesExcept(int interval, Except minutes) {
        if (60 % interval != 0) {
            throw new ArithmeticException("60 ist nicht durch " + interval + "teilbar.");
        } else {
            this.minutes = new int[60/interval];
            for (int i = 0, index = 0; i < 60; i+=interval, index++) {
                if (!FktHelp.IsIntInArray(minutes.values(), i)) {
                    this.minutes[index] = i;
                }
            }
        }
    }

    public int[] getHours() {
        return hours;
    }

    public int[] getMinutes() {
        return minutes;
    }
}