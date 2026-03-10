package lc2025.lc202509.DPAndBinarySearch;

import java.util.Arrays;

public class Class2008 {

    public static void main(String[] args) {
//        int n = 4, rides[][] = {{2,3,5},{1,3,2},{2,4,3},{1,4,1},{3,4,10},{1,3,4}};
        int n = 5, rides[][] = {{2,5,4},{1,5,1}};
        System.out.println(maxTaxiEarnings(n,rides));
    }

    public static long maxTaxiEarnings(int n, int[][] rides) {
        Arrays.sort(rides, (a, b) -> a[0] - b[0]);
        n = Math.max(n, rides.length);
        dp = new long[n + 1];
        Arrays.fill(dp, -1);
        dp[n] = dfs(rides, 0);
        return dp[n] == -1 ? 0 : dp[n];
    }

    public static long[] dp;

    public static long dfs(int[][] rides, int i) {
        if (i == rides.length) return 0;
        if (dp[i] != -1) return dp[i];
        long no = dfs(rides, i + 1);
        int next = binaryFind(rides, rides[i][1]);
        long yes = (rides[i][1] - rides[i][0] + rides[i][2]) + dfs(rides, next);
        dp[i] = Math.max(no, yes);
        return dp[i];
    }

    public static int binaryFind(int[][] rides, int target) {
        int l = 0, r = rides.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (rides[mid][0] >= target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

}
