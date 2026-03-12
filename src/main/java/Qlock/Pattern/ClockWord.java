package Qlock.Pattern;

import Qlock.Pattern.Utils.RuleSet;

public class ClockWord {
    private final String word;
    private final RuleSet ruleSet;

    public ClockWord(String word, RuleSet ruleSet) {
        this.word = word;
        this.ruleSet = ruleSet;
    }

    public String getWord() {
        return word;
    }

    public RuleSet getRuleSet() {
        return ruleSet;
    }
}