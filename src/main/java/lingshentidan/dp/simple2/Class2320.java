package lingshentidan.dp.simple2;

public class Class2320 {

    public static void main(String[] args) {

    }

    public static int countHousePlacements(int n) {
        int MOD = 1000000007;
        int[][] dp = new int[3][n + 1];
        dp[0][0] = 1;
        for (int j = 1; j < 3; j++) {
            dp[j][1] = 1;
        }
        for (int j = 1; j < 2; j++) {
            for (int i = 2; i <= n; i++) {
                dp[j][i] = (dp[j][i - 1] + dp[j - 1][i]) % MOD;
            }
        }
        return 0;
    }


}
