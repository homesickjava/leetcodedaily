package lc202404;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class W0519 {

    public static void main(String[] args) {
        int nums[] = new int[]{3,6,2,1};
        int q[][] = new int[][]{{0, 1}};
        boolean[] ans = isArraySpecial(nums, q);
        for (boolean k : ans)
            System.out.println(k);
    }

    public static int waysToReachStair(int k) {
        int jump = 0;
        int start = 1;
        int[] dp = new int[k + 1];
        dp[0] = 2;
        dp[1] = 4;
        return dp[k];
    }

    public static int process(int k, int last, int current, int jump) {
        if (current - k > 1) return -1;
        if (current == k) return last;
        return process(k, last + 1, current - 1, jump) + process(k, last + 1, current,  (int) (Math.pow(2, jump + 1)));
    }

    public static long sumDigitDifferences(int[] nums) {
        int k = nums.length;
        long ans = 0l;
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++) {
                if (i != j) {

                }
            }
        }
        return 0l;
    }

    public static boolean[] isArraySpecial(int[] nums, int[][] queries) {
        boolean ans[] = new boolean[queries.length];
        Arrays.fill(ans, true);
        int[] sum = isArraySpecial(nums);
        for (int i = 0; i < queries.length; i++) {
            int[] q = queries[i];
            int s = q[0], e = q[1];
            if (sum[e] - sum[s] >= 1) ans[i] = false;
        }
        return ans;
    }

    public static int[] isArraySpecial(int[] nums) {
        int[] ans = new int[nums.length];
        int[] sum = new int[nums.length + 1];
        sum[0] = 0;
        for (int i = 1; i < nums.length; i++) {
            if ((nums[i - 1] % 2) != ((nums[i] + 1) % 2)) {
                ans[i - 1] = 1;
                ans[i] = 1;
            }
            sum[i] += sum[i - 1] + ans[i];
        }
        sum[nums.length] = sum[nums.length - 1];
        return sum;
    }


}
