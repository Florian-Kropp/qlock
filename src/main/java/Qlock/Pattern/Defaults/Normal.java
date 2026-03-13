package Qlock.Pattern.Defaults;

import Qlock.Pattern.*;
import Qlock.Pattern.Utils.Rule;
import Qlock.Pattern.Utils.RuleSet;

import static Qlock.Pattern.Utils.ClockWordHelper.*;
import static Qlock.Utils.FktHelp.*;

public class Normal {

    public static Pattern createNormal() {
        PatternType type = createNormalType();
        return new Pattern("Normal1", type, createNormalLexicon(type), createNormalGrid());
    }

    public static PatternType createNormalType() {
        return new PatternType("Normal", new ClockWord[]{
                new ClockWord("ES", new RuleSet(new Rule(getEveryXMinutes(1), getEveryXHours(1)))),
                new ClockWord("IST", new RuleSet(new Rule(getEveryXMinutes(1), getEveryXHours(1)))),
                new ClockWord("UHR", new RuleSet(new Rule(new int[]{0}, getEveryXHours(1)))),
                new ClockWord("VIERTEL", new RuleSet(new Rule(new int[]{15,45}, getEveryXHours(1)))),
                new ClockWord("NACH", new RuleSet(new Rule(new int[]{5,10,15,20,35}, getEveryXHours(1)))),
                new ClockWord("VOR", new RuleSet(new Rule(new int[]{25,40,45,50,55}, getEveryXHours(1)))),
                new ClockWord("HALB", new RuleSet(new Rule(new int[]{25,30,35}, getEveryXHours(1)))),
                new ClockWord("M_FUENF", new RuleSet(new Rule(new int[]{5,25,35,55}, getEveryXHours(1)))),
                new ClockWord("M_ZEHN", new RuleSet(new Rule(new int[]{10,50}, getEveryXHours(1)))),
                new ClockWord("M_ZWANZIG", new RuleSet(new Rule(new int[]{20,40}, getEveryXHours(1)))),
                new ClockWord("S_EIN", new RuleSet(new Rule(new int[]{0}, new int[]{1,13}))),
                new ClockWord("S_EINS", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{1,13}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{0,12}))),
                new ClockWord("S_ZWEI", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{2,14}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{1,13}))),
                new ClockWord("S_DREI", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{3,15}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{2,14}))),
                new ClockWord("S_VIER", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{4,16}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{3,15}))),
                new ClockWord("S_FUENF", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{5,17}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{4,16}))),
                new ClockWord("S_SECHS", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{6,18}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{5,17}))),
                new ClockWord("S_SIEBEN", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{7,19}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{6,18}))),
                new ClockWord("S_ACHT", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{8,20}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{7,19}))),
                new ClockWord("S_NEUN", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{9,21}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{8,20}))),
                new ClockWord("S_ZEHN", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{10,22}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{9,21}))),
                new ClockWord("S_ELF", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{11,23}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{10,22}))),
                new ClockWord("S_ZWOELF", new RuleSet(new Rule(new int[]{0,5,10,15,20}, new int[]{0,12}), new Rule(new int[]{25,30,35,40,45,50,55}, new int[]{1,23})))
        });
    }

    public static Lexicon createNormalLexicon(PatternType type) {
        return new Lexicon(
                convertArrayToList(
                        new String[]{
                                "ES", "H,0-1,0",
                                "IST", "H,3-5,0",
                                "UHR", "H,8-10,9",
                                "VIERTEL", "H,4-10,2",
                                "NACH", "H,7-10,3",
                                "VOR", "H,0-2,3",
                                "HALB", "H,0-3,4",
                                "M_FUENF", "H,7-10,0",
                                "M_ZEHN", "H,0-3,1",
                                "M_ZWANZIG", "H,4-10,1",
                                "S_EIN", "H,0-3,5",
                                "S_EINS", "H,0-4,5",
                                "S_ZWEI", "H,7-10,5",
                                "S_DREI", "H,0-3,6",
                                "S_VIER", "H,7-10,6",
                                "S_FUENF", "H,7-10,4",
                                "S_SECHS", "H,0-5,7",
                                "S_SIEBEN", "H,0-6,8",
                                "S_ACHT", "H,7-10,7",
                                "S_NEUN", "H,3-6,9",
                                "S_ZEHN", "H,0-3,9",
                                "S_ELF", "H,5-7,4",
                                "S_ZWOELF", "H,6-10,8"
                        },2),11, type);
    }

    public static FileSegment createNormalGrid() {
        return new FileSegment(convertArrayToList(new String[]{
                "E","S","K","I","S","T","Y","F","Ü","N","F",
                "Z","E","H","N","Z","W","A","N","Z","I","G",
                "J","R","X","I","V","I","E","R","T","E","L",
                "V","O","R","F","U","N","K","N","A","C","H",
                "H","A","L","B","X","E","L","F","Ü","N","F",
                "E","I","N","S","Y","M","J","Z","W","E","I",
                "D","R","E","I","P","K","U","V","I","E","R",
                "S","E","C","H","S","X","N","A","C","H","T",
                "S","I","E","B","E","N","Z","W","Ö","L","F",
                "Z","E","H","N","E","U","N","D","U","H","R",
                }, 11));
    }
}
