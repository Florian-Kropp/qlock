package Qlock;

public class FktHelp {

    public static boolean IsIntInArray(int[] arr, int num) {
        for (int i : arr) {
            if (i == num) {
                return true;
            }
        }
        return false;
    }

}
