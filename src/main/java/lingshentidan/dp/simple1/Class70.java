package lingshentidan.dp.simple1;

public class Class70 {

    public static void main(String[] args) {
        System.out.println(climbStairs(1));
    }

    public static int climbStairs(int n) {
        int res = 0;
        int[] dp = new int[n + 1];
        dp[1] = 1; if (n == 1) return dp[n];
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }


}
