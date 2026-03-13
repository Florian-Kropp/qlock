package Qlock.Pattern.Defaults;

import Qlock.Pattern.*;
import Qlock.Pattern.Utils.Rule;
import Qlock.Pattern.Utils.RuleSet;

import static Qlock.Pattern.Utils.ClockWordHelper.*;
import static Qlock.Utils.FktHelp.*;

public class Advanced {

    public static Pattern createAdvanced() {
        PatternType type = createAdvancedType();
        return new Pattern("Advanced1", type, createAdvancedLexicon(type), createAdvancedGrid());
    }

    public static PatternType createAdvancedType() {
        return new PatternType("Advanced", new ClockWord[]{
                new ClockWord("ES", new RuleSet(new Rule(getEveryXMinutes(1), getEveryXHours(1)))),
                new ClockWord("IST", new RuleSet(new Rule(getEveryXMinutes(1), getEveryXHours(1)))),
                new ClockWord("UHR", new RuleSet(new Rule(getEveryXMinutes(1), getEveryXHours(1)))),
                new ClockWord("M_UND", new RuleSet(new Rule(new int[]{21,22,23,24,25,26,27,28,29,31,32,33,34,35,36,37,38,39,41,42,43,44,45,46,47,48,49,51,52,53,54,55,56,57,58,59}, getEveryXHours(1)))),
                new ClockWord("S_UND", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{21,22,23}))),
                new ClockWord("S_NULL", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{0}))),
                new ClockWord("M_EIN", new RuleSet(new Rule(new int[]{21,31,41,51}, getEveryXHours(1)))),
                new ClockWord("S_EIN", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{1,21}))),
                new ClockWord("M_EINS", new RuleSet(new Rule(new int[]{1}, getEveryXHours(1)))),
                new ClockWord("M_ZWEI", new RuleSet(new Rule(new int[]{2,22,32,42,52}, getEveryXHours(1)))),
                new ClockWord("S_ZWEI", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{2,22}))),
                new ClockWord("M_DREI", new RuleSet(new Rule(new int[]{3,13,23,33,43,53}, getEveryXHours(1)))),
                new ClockWord("S_DREI", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{3,13,23}))),
                new ClockWord("M_VIER", new RuleSet(new Rule(new int[]{4,14,24,34,44,54}, getEveryXHours(1)))),
                new ClockWord("S_VIER", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{4,14}))),
                new ClockWord("M_FUENF", new RuleSet(new Rule(new int[]{5,15,25,35,45,55}, getEveryXHours(1)))),
                new ClockWord("S_FUENF", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{5,15}))),
                new ClockWord("M_SECHS", new RuleSet(new Rule(new int[]{6,16,26,36,46,56}, getEveryXHours(1)))),
                new ClockWord("S_SECHS", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{6,16}))),
                new ClockWord("M_SIEB", new RuleSet(new Rule(new int[]{17}, getEveryXHours(1)))),
                new ClockWord("S_SIEB", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{17}))),
                new ClockWord("M_SIEBEN", new RuleSet(new Rule(new int[]{7,27,37,47,57}, getEveryXHours(1)))),
                new ClockWord("S_SIEBEN", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{7,17}))),
                new ClockWord("M_ACHT", new RuleSet(new Rule(new int[]{8,18,28,38,48,58}, getEveryXHours(1)))),
                new ClockWord("S_ACHT", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{8,18}))),
                new ClockWord("M_NEUN", new RuleSet(new Rule(new int[]{9,19,29,39,49,59}, getEveryXHours(1)))),
                new ClockWord("S_NEUN", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{9,19}))),
                new ClockWord("M_ZEHN", new RuleSet(new Rule(new int[]{10,13,14,15,16,17,18,19}, getEveryXHours(1)))),
                new ClockWord("S_ZEHN", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{10,13,14,15,16,17,18,19}))),
                new ClockWord("M_ELF", new RuleSet(new Rule(new int[]{11}, getEveryXHours(1)))),
                new ClockWord("S_ELF", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{11}))),
                new ClockWord("M_ZWOELF", new RuleSet(new Rule(new int[]{12}, getEveryXHours(1)))),
                new ClockWord("S_ZWOELF", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{12}))),
                new ClockWord("M10_ZWAN", new RuleSet(new Rule(new int[]{20,21,22,23,24,25,26,27,28,29}, getEveryXHours(1)))),
                new ClockWord("M10_DREI", new RuleSet(new Rule(new int[]{30,31,32,33,34,35,36,37,38,39}, getEveryXHours(1)))),
                new ClockWord("M10_VIER", new RuleSet(new Rule(new int[]{40,41,42,43,44,45,46,47,48,49}, getEveryXHours(1)))),
                new ClockWord("M10_FUENF", new RuleSet(new Rule(new int[]{50,51,52,53,54,55,56,57,58,59}, getEveryXHours(1)))),
                new ClockWord("M_SSIG", new RuleSet(new Rule(new int[]{30,31,32,33,34,35,36,37,38,39}, getEveryXHours(1)))),
                new ClockWord("M_ZIG", new RuleSet(new Rule(new int[]{20,21,22,23,24,25,26,27,28,29,40,41,42,43,44,45,46,47,48,49,50,51,52,53,54,55,56,57,58,59}, getEveryXHours(1)))),
                new ClockWord("S_ZWANZIG", new RuleSet(new Rule(getEveryXMinutes(1), new int[]{20,21,22,23})))
        });
    }

    public static FileSegment createAdvancedGrid() {
        return new FileSegment(convertArrayToList(new String[]{
                "E", "S", "W", "L", "I", "S", "T", "V", "B", "F", "Ü", "N", "F", "O", "V", "O", "R", "C", "E", "W",
                "Q", "Z", "X", "P", "Z", "W", "E", "I", "N", "S", "I", "E", "B", "E", "N", "Q", "W", "N", "J", "A",
                "W", "P", "K", "L", "W", "D", "R", "E", "I", "E", "D", "U", "V", "K", "O", "S", "I", "J", "O", "H",
                "R", "T", "B", "H", "Ö", "B", "T", "R", "A", "C", "S", "N", "I", "Q", "Ü", "T", "K", "Z", "T", "B",
                "X", "T", "H", "A", "L", "B", "R", "T", "B", "H", "V", "U", "B", "Z", "S", "G", "A", "E", "Z", "A",
                "Q", "I", "U", "C", "F", "X", "I", "E", "Z", "S", "X", "L", "N", "G", "N", "A", "C", "H", "U", "B",
                "D", "F", "C", "H", "B", "O", "Ö", "L", "I", "U", "C", "L", "M", "P", "A", "V", "B", "N", "K", "V",
                "C", "V", "Z", "T", "V", "I", "G", "F", "G", "N", "B", "V", "C", "X", "Y", "Ä", "N", "J", "M", "G",
                "V", "U", "N", "D", "Q", "X", "U", "K", "A", "Z", "W", "A", "N", "Z", "I", "G", "S", "U", "H", "R",
                "B", "I", "L", "L", "N", "Z", "N", "F", "Y", "U", "T", "G", "A", "Q", "W", "E", "R", "T", "Z", "E",
                "N", "U", "K", "L", "M", "W", "S", "Ü", "H", "J", "A", "S", "L", "V", "O", "P", "H", "J", "I", "R",
                "M", "K", "J", "U", "Z", "E", "I", "N", "S", "E", "C", "H", "S", "I", "E", "B", "E", "N", "K", "T",
                "O", "J", "D", "R", "E", "I", "D", "F", "I", "J", "H", "M", "Z", "E", "U", "I", "O", "E", "L", "F",
                "K", "H", "R", "H", "H", "R", "Q", "P", "O", "V", "T", "Ö", "L", "R", "L", "Z", "H", "U", "J", "Z",
                "L", "G", "A", "Z", "N", "Z", "C", "V", "F", "X", "C", "L", "H", "G", "I", "Q", "B", "N", "Q", "U",
                "Ö", "T", "V", "B", "U", "I", "O", "U", "N", "D", "G", "V", "B", "J", "K", "A", "G", "N", "A", "I",
                "U", "N", "Z", "W", "Ö", "L", "F", "A", "P", "T", "F", "C", "N", "M", "H", "D", "R", "E", "I", "O",
                "Q", "L", "V", "F", "P", "J", "Ü", "Q", "A", "G", "M", "N", "ß", "Q", "R", "H", "L", "I", "L", "J",
                "Ü", "K", "I", "Z", "W", "A", "N", "H", "J", "Z", "Q", "V", "I", "E", "R", "I", "B", "K", "Q", "Z",
                "H", "J", "U", "B", "Z", "U", "F", "O", "K", "I", "Z", "I", "G", "K", "J", "H", "U", "K", "C", "J"
        }, 20));
    }
    public static Lexicon createAdvancedLexicon(PatternType type) {
        return new Lexicon(
                convertArrayToList(
                        new String[]{
                                "ES", "H,0-1,0",
                                "IST", "H,4-6,0",
                                "UHR", "H,17-19,8",
                                "M_UND", "H,7-9,15",
                                "S_UND", "H,1-3,8",
                                "S_NULL", "V,11,3-6",
                                "M_EIN", "H,5-7,11",
                                "S_EIN", "H,6-8,1",
                                "M_EINS", "H,5-8,11",
                                "M_ZWEI", "V,5,9-12",
                                "S_ZWEI", "H,4-7,1",
                                "M_DREI", "H,2-5,12",
                                "S_DREI", "H,5-8,2",
                                "M_VIER", "V,13,10-13",
                                "S_VIER", "V,7,0-3",
                                "M_FUENF", "V,7,9-12",
                                "S_FUENF", "H,9-12,0",
                                "M_SECHS", "H,8-12,11",
                                "S_SECHS", "V,9,1-5",
                                "M_SIEB", "H,12-15,11",
                                "S_SIEB", "H,9-12,1",
                                "M_SIEBEN", "H,12-17,11",
                                "S_SIEBEN", "H,9-14,1",
                                "M_ACHT", "V,10,10-13",
                                "S_ACHT", "V,3,4-7",
                                "M_NEUN", "V,17,11-14",
                                "S_NEUN", "V,11,0-3",
                                "M_ZEHN", "V,4,11-14",
                                "S_ZEHN", "V,17,3-6",
                                "M_ELF", "H,17-19,12",
                                "S_ELF", "V,7,5-7",
                                "M_ZWOELF", "H,2-6,16",
                                "S_ZWOELF", "V,4,1-5",
                                "M10_ZWAN", "H,3-6,18",
                                "M10_DREI", "H,15-18,16",
                                "M10_VIER", "H,11-14,18",
                                "M10_FUENF", "V,6,16-19",
                                "M_SSIG", "V,12,17-19",
                                "M_ZIG", "H,10-12,19",
                                "S_ZWANZIG", "H,9-15,8"
                        },2),20, type);
    }

}
