package lc2025.lc202509.DPAndBinarySearch;

import java.util.Arrays;

public class Class1235 {

    public static void main(String[] args) {
        int []startTime = {1,2,3,4,6}, endTime = {3,5,10,6,9}, profit = {20,20,100,70,60};
        System.out.println(jobScheduling(startTime,endTime,profit));
    }

    public static int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int N = startTime.length;
        int [][]jobs = new int[N][3];
        for (int i = 0; i < N; i++) {
            int arr[] = new int[]{startTime[i], endTime[i], profit[i]};
            jobs[i] = arr;
        }
        Arrays.sort(jobs, (a, b) -> a[0] - b[0]);
        dp = new int[N];
        Arrays.fill(dp, -1);
        dp[N - 1] = dfs(jobs, 0);
        return dp[N - 1];
    }

    static int[] dp;

    public static int dfs(int [][]jobs, int i) {
        if (i == jobs.length) {
            return 0;
        }
        if (dp[i] != -1) {
            return dp[i];
        }
        int no = dfs(jobs, i + 1);
        int next = binaryFind(jobs, jobs[i][1]);
        int yes = jobs[i][2] + dfs(jobs, next);
        dp[i] = Math.max(no, yes);
        return dp[i];
    }

    public static int binaryFind(int [][]jobs, int target) {
        int l = 0, r = jobs.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (jobs[mid][0] >= target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

}
