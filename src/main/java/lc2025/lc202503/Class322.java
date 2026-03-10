package lc2025.lc202503;

import java.util.Arrays;

public class Class322 {

    public static void main(String[] args) {

    }

    static int res = Integer.MAX_VALUE;

    public static int coinChange(int[] coins, int amount) {
        int N = coins.length;
        int dp[] = new int[amount + 1];
        dp[0] = 0;
        Arrays.fill(dp, amount + 1);
        for (int i = 1; i <= amount; i++) {
            for (int j = 0; j < N; j++) {
                if (coins[j] <= i) dp[j] = 1;
                else {

                }
            }
        }
        for (int i = 0; i < N; i++) {
            if (coins[i] <= amount) dp[i] = 1;
            else {
                dp[i] = dp[coins[i] - amount] + 1;
            }
        }

        return 0;
    }

}
