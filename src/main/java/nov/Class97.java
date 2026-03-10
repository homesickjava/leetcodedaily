package nov;

import java.util.Arrays;

public class Class97 {

    public static void main(String[] args) {
        System.out.println(isInterleave("aa", "ab", "aaba"));
    }

    public static boolean isInterleave(String s1, String s2, String s3) {
        int N = s1.length();
        int M = s2.length();
        int K = s3.length();
        if (N + M != K) {
            return false;
        }
        boolean [][]dp = new boolean[N + 1][M + 1];
        dp[0][0] = true;
        for (int i = 1; i <= N && s1.charAt(i - 1) == s3.charAt(i - 1); i++)
            dp[i][0] = true;
        for (int j = 1; j <= M && s2.charAt(j - 1) == s3.charAt(j - 1); j++)
            dp[0][j] = true;
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= M; j++) {
                dp[i][j] =
                        (dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1)) ||
                                (dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1));
            }
        }
        return dp[N][M];
    }

    public static boolean isInterleave2(String s1, String s2, String s3) {
        int N = s1.length();
        int M = s2.length();
        int K = s3.length();
        if (N + M != K) {
            return false;
        }
        if (N + M + K == 0) {
            return true;
        } else if (N == 0) {
            return s2.equals(s3);
        } else if (M == 0) {
            return s1.equals(s3);
        }
        String[][][] dp = new String[N][M][K];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                Arrays.fill(dp[i][j], "");
            }
        }
        int i = 0, j = 0, k = 0;
        while ((i < N && k < K) || ( k < K && j < M )) {
            if (i < N && k < K && s3.charAt(k) == s1.charAt(i)) {
                while (i < N && k < K && s3.charAt(k) == s1.charAt(i)) {
                    i++;
                    k++;
                }
                if (j == M) {
                    if (k >= 2) {
                        dp[i - 1][j - 1][k - 1] = dp[i - 1][j - 1][k - 2] + "1";
                    } else {
                        dp[i - 1][j - 1][k - 1] = "1";
                    }
                } else {
                    if (k >= 2) {
                        dp[i - 1][j][k - 1] = dp[i - 1][j][k - 2] + "1";
                    } else {
                        dp[i - 1][j][k - 1] = "1";
                    }
                }
            } else if (j < M && k < K && s3.charAt(k) == s2.charAt(j)) {
                while (j < M && k < K && s3.charAt(k) == s2.charAt(j)) {
                    j++;
                    k++;
                }
                if (i == N) {
                    if (k >= 2) {
                        dp[i - 1][j - 1][k - 1] = dp[i - 1][j - 1][k - 2] + "2";
                    } else {
                        dp[i - 1][j - 1][k - 1] = "2";
                    }
                } else {
                    if (k >= 2) {
                        dp[i][j - 1][k - 1] = dp[i][j - 1][k - 2] + "2";
                    } else {
                        dp[i][j - 1][k - 1] = "2";
                    }
                }
            } else {
                return false;
            }
        }
        String str =  dp[N - 1][M - 1][K - 1];
        return !str.equals("1") && !str.equals("2");
    }

}
