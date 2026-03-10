package sep;

import java.util.Arrays;

public class Class1561 {

    public static void main(String[] args) {
        int[] piles = new int[]{9,8,7,6,5,1,2,3,4};
        System.out.println(maxCoins(piles));
    }

    public static int maxCoins(int[] piles) {
        Arrays.sort(piles);
        int n = piles.length;
        int m = n / 3;
        int ans = 0;
        int idx = n - 1 - 1;
        while ( m >= 1) {
            ans += piles[idx];
            idx = idx - 2;
            m--;
        }
        return ans;
    }

}
