import java.util.ArrayList;

public interface ClockUpdateListener {
    //Wer listenen will, braucht eine Function die diese ArrayList verarbeiten kann
    public void onUpdate(ArrayList<ClockWord> activeWords);
}
