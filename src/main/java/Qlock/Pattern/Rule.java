package Qlock.Pattern;

import java.util.ArrayList;

public class Rule {

    private ArrayList<int[]> rule;

    public Rule(int[] minutes, int[] hours) {
        rule = new ArrayList<>();
        rule.add(minutes);
        rule.add(hours);
    }

    public boolean search(int minute, int hour) {
        boolean result = true;
        for (int i : rule.get(0)) {
            if (i == minute)
        }
    }

    public int[][] getRule() {
        return rule.toArray(new int[2][]);
    }

}
