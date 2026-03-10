package jisuanzhihun;

import java.util.Arrays;

public class Class322 {

    public static void main(String[] args) {
        int amount = 0, coins[] = {1};
        System.out.println(coinChange(coins, amount));
    }

    public static int coinChange(int[] coins, int amount) {
        int N = coins.length;
        int dp[] = new int[amount + 1];
        if (amount == 0) return 0;
        Arrays.fill(dp, amount + 1);
        for (int c : coins) {
            if (c <= amount)
                dp[c] =  1 ;
        }
        for (int i = 0; i < N; i++) {
            for (int j = coins[i]; j <= amount; j++) {
                dp[j] = Math.min(dp[j], dp[j - coins[i]] + 1);
            }
        }
        return dp[amount] = dp[amount] == amount + 1 ? -1 : dp[amount];
    }

}
