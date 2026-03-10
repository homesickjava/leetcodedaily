package lc2025.lc202509.DPAndBinarySearch;

import java.util.*;

public class Class1751 {

    public static void main(String[] args) {
        int [][]events = {{1,2,4},{3,4,3},{2,3,10}};
        System.out.println(maxValue(events, 2));
    }

    public static int maxValue(int[][] events, int k) {
        int N = events.length;
        Arrays.sort(events, (a, b) -> a[0] - b[0]);
        dp = new int[k + 1][N];
        for (int i = 0; i < k + 1; i++) {
            Arrays.fill(dp[i],-1);
        }
        dp[k][N - 1] = dfs(events, k, 0);
        return dp[k][N - 1];
    }

    public static int[][] dp;

    public static int dfs(int [][]events, int k, int i) {
        if (k == 0 || i == events.length) return 0;
        if (dp[k][i] != -1) return dp[k][i];
        int no = dfs(events, k, i + 1);
        int next = binaryFind(events, events[i][1]);
        int yes = events[i][2] + dfs(events, k - 1, next);
        dp[k][i] = Math.max(no, yes);
        return dp[k][i];
    }

    public static int binaryFind(int [][]events, int target) {
        int l = 0, r = events.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (events[mid][0] <= target) {
                l = mid+1;
            } else {
                r = mid;
            }
        }
        return l;
    }


}
