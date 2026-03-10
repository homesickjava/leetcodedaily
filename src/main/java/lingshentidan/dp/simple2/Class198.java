package lingshentidan.dp.simple2;

public class Class198 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,2,3,1};
        System.out.println(rob(nums));
    }

    public static int rob(int[] nums) {
        int N = nums.length;
        int dp[] = new int[N];
        dp[0] = nums[0];
        for (int i = 1; i < N; i++) {
            if (i >= 2) {
                dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2]);
            } else {
                dp[i] = Math.max(dp[i - 1], nums[i]);
            }
        }
        return dp[N - 1];
    }

}
