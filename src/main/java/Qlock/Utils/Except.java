package Qlock.Utils;

public record Except(int[] values) {

    @Override
    public int[] values() {
        return values;
    }
}
