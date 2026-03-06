import java.util.*;

public enum ClockWord {

    //Statische ClockWords
    ES_IST(-1), DREI(-1), VIERTEL(-1), VOR(-1),
    NACH(-1), HALB(-1), UHR(-1), NULL(-1),

    //Minuten ClockWords
    M_UND(-1), M_EIN(1), M_EINS(1), M_ZWEI(2), M_DREI(3), M_VIER(4), M_FUENF(5), M_SECHS(6), M_SIEB(7),
    M_SIEBEN(7), M_ACHT(8), M_NEUN(9), M_ZEHN(10), M_ELF(11), M_ZWOELF(12), M10_ZWAN(20), M_ZWANZIG(20), M10_DREI(30),
    M10_VIER(40), M10_FUENF(50), M_SSIG(-1), M_ZIG(-1),

    //Stunden ClockWords
    S_NULL(0), S_EIN(1), S_ZWEI(2), S_DREI(3), S_VIER(4), S_FUENF(5),
    S_SECHS(6), S_SIEBEN(7), S_ACHT(8), S_NEUN(9), S_ZEHN(10),
    S_ELF(11), S_ZWOELF(12), S_UND(-1), S_ZWANZIG(20);

    private final int value;

    ClockWord(int value) {this.value = value;}

    public int getValue() {return value;}

    public static ClockWord getEnumByHour(int hour) {
        int h = hour % 12;
        if (h == 0) h = 12;
        for (ClockWord word : ClockWord.values()) {
            if (word.name().startsWith("S_") && word.getValue() == h) {
                return word;
            }
        }
        return NULL;
    }

    public static ArrayList<ClockWord> getEnumsByMinute(int minute) {
        ArrayList<ClockWord> list = new ArrayList<>();
        minute = (minute / 5) * 5;
        if (minute == 0) list.add(UHR);
        if (minute == 5) list.addAll(List.of(M_FUENF, NACH));
        if (minute == 10) list.addAll(List.of(M_ZEHN, NACH));
        if (minute == 15) list.addAll(List.of(VIERTEL, NACH));
        if (minute == 20) list.addAll(List.of(M_ZWANZIG, NACH));

        if (minute == 25) list.addAll(List.of(M_FUENF, VOR, HALB));
        if (minute == 30) list.add(HALB);
        if (minute == 35) list.addAll(List.of(M_FUENF, NACH, HALB));

        if (minute == 40) list.addAll(List.of(M_ZWANZIG, VOR));
        if (minute == 45) list.addAll(List.of(DREI, VIERTEL));
        if (minute == 50) list.addAll(List.of(M_ZEHN, VOR));
        if (minute == 55) list.addAll(List.of(M_FUENF, VOR));
        return list;
    }
}

