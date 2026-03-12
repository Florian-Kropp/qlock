package Qlock.Pattern.Utils;

import java.util.ArrayList;
import java.util.Arrays;

public class RuleSet {

    private final ArrayList<Rule> rules;

    public RuleSet(Rule... rules) {
        this.rules = new ArrayList<>(Arrays.asList(rules));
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

    public void addRules(Rule[] rules) {
        this.rules.addAll(Arrays.asList(rules));
    }

    public ArrayList<Rule> getRules() {
        return rules;
    }
}
