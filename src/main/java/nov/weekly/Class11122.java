package nov.weekly;

public class Class11122 {



    public int countGoodStrings(int low, int high, int zero, int one) {
        int [][]dp = new int[high][high];
        dp[0][0] = 0;
        for (int i = 0; i < high; i++) {
            for (int j = 0; j < high; j++) {
                dp[i][j] = dp[i][j - 1] + dp[i - 1][j];
            }
        }
        return 0;
    }

}
