package dec.daily;

public class Class1703 {

    public int minMoves(int[] nums, int k) {
        int n = nums.length;
        int [][]dp = new int[n][k];
        int dpIdx = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                dp[i][dpIdx++] = i;
                while (dpIdx < k) {
                    dp[i-dp[i][--dpIdx]][dpIdx] = i - dp[i-dp[i][--dpIdx]][dpIdx];
                }
            }
        }
        return 0;
    }


}
