package lc2025.lc202501;

import java.util.Arrays;

public class Class3219 {

    public static void main(String[] args) {
        int m = 6, n = 3, horizontalCut[] = new int[]{2,3,2,3,1}, verticalCut[] = new int[]{1,2};
        System.out.println(minimumCost(m, n, horizontalCut, verticalCut));
    }

    public static long minimumCost(int m, int n, int[] horizontalCut, int[] verticalCut) {
        long min1 = 0l, min2 = 0l;
        for (int i = 0; i < m - 1; i++) {
            min1 += horizontalCut[i];
            min2 += horizontalCut[i] * n;
        }
        for (int i = 0; i < n - 1; i++) {
            min1 += verticalCut[i] * m;
            min2 += verticalCut[i];
        }
        long min = Math.min(min1, min2);
        return min;
    }
}
