public enum ClockWordAdvanced {

    ES_IST, UHR,

    M_UND, M_EIN, M_EINS, M_ZWEI, M_DREI, M_VIER, M_FUENF, M_SECHS, M_SIEB,
    M_SIEBEN, M_ACHT, M_NEUN, M_ZEHN, M_ELF, M_ZWOELF, M10_ZWAN, M10_DREI,
    M10_VIER, M10_FUENF, M_SSIG, M_ZIG,

    S_UND, S_NULL, S_EIN, S_ZWEI, S_DREI, S_VIER, S_FUENF, S_SECHS, S_SIEBEN, S_ACHT, S_NEUN,
    S_ZEHN, S_ELF, S_ZWOELF, S_ZWANZIG;

    //private final int value;

    //ClockWordAdvanced(int value) {this.value = value;}

    //public int getValue() {return value }

    public static ClockWordAdvanced getEnumByHour(int hour) {
        return NULL;
    }
}
