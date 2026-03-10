package lc2025.lc202503;


public class Class1143 {

    public static void main(String[] args) {
        String text1 = "oxcpqrsvwf", text2 = "shmtulqrypy";
        System.out.println(longestCommonSubsequence(text1, text2));
    }

    public static int longestCommonSubsequence(String text1, String text2) {
        int M = text1.length(), N = text2.length();
        int [][]dp = new int[M][N];
        char[] arr1 = text1.toCharArray();
        char[] arr2 = text2.toCharArray();
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                if (arr1[i] == arr2[j]) {
                    dp[i][j] = i > 0 && j > 0 ? 1 + dp[i - 1][j - 1] : 1;
                } else {
                    dp[i][j] = (i == 0 && j == 0) ? 0 :
                            (i == 0 && j > 0) ? dp[i][j - 1] :
                                    (j == 0 && i > 0) ? dp[i - 1][j] :
                                            Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[M - 1][N - 1];
    }

}
