import java.util.*;

public enum ClockWord {

    //Statische ClockWords
    ES_IST(-1), DREI(-1), VIERTEL(-1), VOR(-1),
    NACH(-1), HALB(-1), UHR(-1), NULL(-1),

    //Minuten ClockWords
    M_FUENF(5), M_ZEHN(10), M_ZWANZIG(20),

    //Stunden ClockWords
    S_EIN(1), S_ZWEI(2), S_DREI(3), S_VIER(4), S_FUENF(5),
    S_SECHS(6), S_SIEBEN(7), S_ACHT(8), S_NEUN(9), S_ZEHN(10),
    S_ELF(11), S_ZWOELF(12);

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

