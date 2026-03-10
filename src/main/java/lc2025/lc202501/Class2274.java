package lc2025.lc202501;

import java.util.Arrays;

public class Class2274 {

    public static void main(String[] args) {
        int[] sp = new int[]{35, 48};
        System.out.println(maxConsecutive(28, 50, sp));
    }

    public static int maxConsecutive(int bottom, int top, int[] special) {
        Arrays.sort(special);
        int max = Math.max(special[0] - bottom, top - special[special.length - 1]);
        for (int i = 1; i < special.length; i++) {
            max = Math.max(special[i] - special[i - 1] - 1, max);
        }
        return max;
    }

}
