package jisuanzhihun;

import java.util.Arrays;

public class Class2952 {

    public static void main(String[] args) {
        int coins[] = new int[]{1,4,10,5,7,19};
        int target = 19;
        System.out.println(minimumAddedCoins(coins, target));
    }

    public static int minimumAddedCoins(int[] coins, int target) {
        Arrays.sort(coins);
        int res = 0;
        int s = 1;
        int i = 0;
        while (s <= target) {
            if (i < coins.length && coins[i] <= s) {
                s += coins[i];
                i++;
            } else {
                s *= 2;
                res++;
            }
        }
        return res;
    }


}
