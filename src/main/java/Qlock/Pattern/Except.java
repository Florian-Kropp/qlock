package Qlock.Pattern;

public record Except(int[] values) {

    @Override
    public int[] values() {
        return values;
    }
}
