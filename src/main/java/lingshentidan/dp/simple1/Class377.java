package lingshentidan.dp.simple1;

import java.util.Arrays;

public class Class377 {

    public static void main(String[] args) {

    }

    public static int combinationSum4(int[] nums, int target) {
        int N = nums.length;
        int dp[] = new int[target + 1];
        Arrays.sort(nums);
        dp[0] = 1;
        for (int i = 1; i <= target; i++) {
            for (int j = 0; j < N; j++) {
                int num = nums[j];
                if (num <= i) {
                    dp[i] += dp[i - num];
                }
            }
        }
        return dp[target];
    }



}
