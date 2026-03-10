package nov;

public class Class790 {

    public static void main(String[] args) {
        System.out.println(numTilings(30));
    }

    public static int numTilings(int n) {
        int mod = 1000000000 + 7;
        /**
         * dp表示贴瓷砖的4种状态
         * 在i列中
         * dp[i][0] : 一块瓷砖都不铺， = dp[i - 1][3]
         * dp[i][1] : 瓷砖只覆盖了上面， dp[i - 1][2] + dp[i - 1][0]
         * dp[i][2] : 瓷砖只覆盖了下面， dp[i - 1][1] + dp[i - 1][0]
         * dp[i][3] : 瓷砖覆盖了上下全部， dp[i - 1][0] + dp[i - 1][1] + dp[i - 1][2] + dp[i - 1][3]
         */
        int dp[][] = new int[1020][4]; //由题意给出的数据量来设计数组长度
        dp[0][0] = 1;
        dp[0][3] = 1;
        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i - 1][3];
            dp[i][1] = (dp[i - 1][2] + dp[i - 1][0]) % mod;
            dp[i][2] = (dp[i - 1][1] + dp[i - 1][0]) % mod;
            dp[i][3] = (((dp[i - 1][0] + dp[i - 1][1]) % mod + dp[i - 1][2]) % mod + dp[i - 1][3]) % mod;
        }
        return dp[n - 1][3] % mod;
    }

}
