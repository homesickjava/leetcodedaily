package oct;

public class Class516 {

    public int longestPalindromeSubseq(String s) {
        if (s == null || s.length() == 0 )
            return 0;
        char str[] = s.toCharArray();
        int n = str.length;
        int dp[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
            if (i < n - 1)
                dp[i][i+1] = str[i] == str[i + 1] ? 2 : 1;
        }
        for (int L = n - 3; L >= 0; L--) {
            for (int R = L + 2; R < n; R++) {
                dp[L][R] = Math.max(dp[L + 1][R], dp[L][R - 1]);
                if (str[L] == str[R]) {
                    dp[L][R] = Math.max(dp[L][R], 2 + dp[L + 1][R - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }

}
