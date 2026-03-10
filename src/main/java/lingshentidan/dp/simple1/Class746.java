package lingshentidan.dp.simple1;

public class Class746 {

    public static void main(String[] args) {
        int[] cost = new int[]{1,100,1,1,1,100,1,1,100,1};
        System.out.println(minCostClimbingStairs(cost));
    }

    public static int minCostClimbingStairs(int[] cost) {
        int N = cost.length;
        int dp[] = new int[N + 1];
        dp[0] = cost[0];
        dp[1] = cost[1];
        for (int i = 2; i <= N; i++) {
            dp[i] = Math.min(dp[i - 1], dp[i - 2]);
            if (i < N) dp[i] += cost[i];
        }
        return dp[N];
    }



}
