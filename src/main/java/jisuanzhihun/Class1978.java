package jisuanzhihun;

import java.util.Arrays;

public class Class1978 {

    public static void main(String[] args) {
        int[] coins = new int[]{1,4,10,3,1};
        System.out.println(getMaximumConsecutive(coins));
    }

    public static int getMaximumConsecutive(int[] coins) {
        Arrays.sort(coins);
        int res = 0, i = 0;
        long s = 1;
        while (i < coins.length) {
            if (coins[i] <= s) {
                s += coins[i];
            }
            i++;
            res = Math.max(res, (int) s);
        }
        return res;
    }

}
