package lc202403;

import java.util.Arrays;

public class Class2369 {

    public static void main(String[] args) {
        int nums[] = new int[]{4,4,4,5,6};
        System.out.println(validPartition(nums));
    }

    // [start, end)
    public static boolean validPartition(int[] nums, int start, int end) {
        int N = nums.length;
        //递归结束条件
        if (end - start < 2) return false;
        //第一种情况：[0,2) && [2, end]
        boolean first = nums[start] == nums[start + 1];
        //第二种情况：[0,3) && [3, end]
        boolean second = start + 2 < N && ((nums[start] == nums[start + 1] && nums[start] == nums[start + 2]) ||
                (nums[start + 2] == (nums[start + 1] + 1) && nums[start + 1] == (nums[start] + 1)));
        return (first || second) && (validPartition(nums, start + 2, N) || validPartition(nums, start + 3, N));
    }

    public static boolean validPartition(int[] nums) {
        return validPartition2(nums, 0, nums.length);
    }

    public static boolean validPartition2(int[] nums, int start, int end) {
        int N = nums.length;
        boolean []dp = new boolean[N + 1];
        dp[0] = true;
        for (int i = 1; i <= N; i++) {
            if (i >= 2) {
                dp[i] = dp[i - 2] && (isValid2(nums[i - 2], nums[i - 1]));
            }
            if (i >= 3) {
                dp[i] = dp[i] ||
                        dp[i - 3] && (isValid3(nums[i - 3], nums[i - 2], nums[i - 1]));
            }
        }
        return dp[N];
    }

    public static boolean isValid2(int i, int j) {
        return i == j;
    }

    public static boolean isValid3(int i, int j, int k) {
        return ((i == j && j == k)
                || (i + 1 == j && j + 1 == k));
    }
}
