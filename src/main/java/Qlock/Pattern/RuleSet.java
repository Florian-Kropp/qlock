package Qlock.Pattern;

import java.util.ArrayList;

public class RuleSet {

    private final ArrayList<Rule> rules;

    public RuleSet() {
        rules = new ArrayList<>();
    }

    public boolean search(int minute, int hour) {
        for (Rule rule : rules) {
            if (rule.search(minute, hour)) {
                return true;
            }
        }
        return false;
    }

    public void addRule(Rule rule) {
        rules.add(rule);
    }

}
