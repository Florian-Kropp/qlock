import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Controller {
    private HashMap<ClockWord, ArrayList<CharLabel>> labelXWordMap;
    private ArrayList<CharLabel> allLabels;
    private QlockFrame frame;
    private PatternManager patternManager;

    public void init() {
        labelXWordMap = new HashMap<>();
        allLabels = new ArrayList<>();
        frame = setUpFrame();
        patternManager = new PatternManager();
        buildLabels(frame.getPanelCenter(), false);
        frame.setVisible(true);
        buildLabelXWordMap();
        Clock qlock = new Clock();
        qlock.addClockUpdateListener(this::onUpdate);
        qlock.startClock();
    }

    private void onUpdate(ArrayList<ClockWord> activeWords) {
        deactivateAllLabels();
        activateLabels(activeWords);
    }

    private void deactivateAllLabels() {
        for (CharLabel label : allLabels) {
            label.setState(false);
        }
    }

    private void activateLabels(ArrayList<ClockWord> activeWords) {
        for (ClockWord word : activeWords) {
            ArrayList<CharLabel> labelList = labelXWordMap.get(word);
            for (CharLabel label : labelList) {
                label.setState(true);
            }
        }
    }

    private void buildLabelXWordMap() {
        mapWords(ClockWord.ES_IST, 0, 1, 3, 4, 5);
        mapWords(ClockWord.DREI, 22, 23, 24, 25);
        mapWords(ClockWord.VIERTEL, 26, 27, 28, 29, 30, 31, 32);
        mapWords(ClockWord.VOR, 33, 34, 35);
        mapWords(ClockWord.NACH, 40, 41, 42, 43);
        mapWords(ClockWord.HALB, 44, 45, 46, 47);
        mapWords(ClockWord.UHR, 107, 108, 109);
        mapWords(ClockWord.M_FUENF, 7, 8, 9, 10);
        mapWords(ClockWord.M_ZEHN, 11, 12, 13, 14);
        mapWords(ClockWord.M_ZWANZIG, 15, 16, 17, 18, 19, 20, 21);
        mapWords(ClockWord.S_EIN, 55, 56, 57, 58);
        mapWords(ClockWord.S_ZWEI, 62, 63, 64, 65);
        mapWords(ClockWord.S_DREI, 66, 67, 68, 69);
        mapWords(ClockWord.S_VIER, 73, 74, 75, 76);
        mapWords(ClockWord.S_FUENF, 51, 52, 53, 54);
        mapWords(ClockWord.S_SECHS, 77, 78, 79, 80, 81);
        mapWords(ClockWord.S_SIEBEN, 88, 89, 90, 91, 92, 93);
        mapWords(ClockWord.S_ACHT, 84, 85, 86, 87);
        mapWords(ClockWord.S_NEUN, 102, 103, 104, 105);
        mapWords(ClockWord.S_ZEHN, 99, 100, 101, 102);
        mapWords(ClockWord.S_ELF, 49, 50, 51);
        mapWords(ClockWord.S_ZWOELF, 94, 95, 96, 97 ,98);
    }

    private void mapWords(ClockWord word, int... indices) {
        ArrayList<CharLabel> list = new ArrayList<>();
        for (int i : indices) {
            list.add(allLabels.get(i));
        }
        labelXWordMap.put(word, list);
    }

    private QlockFrame setUpFrame() {
        int ROW_COUNT = 10;
        int COLUMN_COUNT = 11;
        int WINDOW_WIDTH = 500;
        int WINDOW_HEIGHT = 500;
        return new QlockFrame(ROW_COUNT, COLUMN_COUNT, WINDOW_WIDTH, WINDOW_HEIGHT);
    }

    private void buildLabels(JPanel panelCenter, boolean isAdvanced) {
        CharLabel label;
        String[] qlockChars = (isAdvanced ? stepsOf1 : stepsOf5);
        for (String c : qlockChars) {
            label = new CharLabel(c);
            panelCenter.add(label);
            allLabels.add(label);
        }
    }
}
