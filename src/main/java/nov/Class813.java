package nov;


import java.math.BigDecimal;

public class Class813 {

    public static void main(String[] args) {
        int []nums = new int[]{4,1,7,2,3,5,1,6};
        System.out.println(largestSumOfAverages(nums, 4));
    }

    public static double largestSumOfAverages(int[] nums, int k) {
        int n = nums.length;
        double dp[][] = new double[n + 1][k];
        int sum = 0;
        for (int i = 0; i <= n; i++) {
            sum += nums[i];
            dp[i + 1][1] = sum/(i + 1);
        }
        return search(n, k, nums, dp);
    }

    public static double search(int n, int k, int nums[], double dp[][]) {
        if (dp[n][k] > 0) return dp[n][k];
        if (n < k) return 0;
        double cur = 0;
        for (int i = n - 1; i >= 0; i--) {
            cur += nums[i];
            dp[n][k] = Math.max(dp[n][k], search(i, k - 1, nums, dp) + cur / (n - i));
        }
        return dp[n][k];
    }

}
