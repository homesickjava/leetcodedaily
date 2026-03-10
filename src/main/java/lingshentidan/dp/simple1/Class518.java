package lingshentidan.dp.simple1;

public class Class518 {

    public static void main(String[] args) {
        int coins[] = new int[]{1,2,5};
        System.out.println(change(5, coins));
    }

    public static int change(int amount, int[] coins) {
        int N = coins.length;
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        for (int i = 0; i < N; i++) {
            for (int j = coins[i]; j <= amount; j++) {
                dp[j] += dp[j - coins[i]];
            }
        }
        return dp[amount];
    }


}
