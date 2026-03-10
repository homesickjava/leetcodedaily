package oct;


import java.util.EventListener;
import java.util.IllegalFormatCodePointException;

public class Class5 {

    public static void main(String[] args) {
        Class5 obj = new Class5();
        String s = "babad";
        System.out.println(obj.longestPalindrome(s));
    }

    public static String longestPalindrome(String s) {
        if (s == null || s .length() < 2)
            return s;
        char []str = s.toCharArray();
        int n = s.length();
        int start = 0, end = 0;
        for (int i = 0; i < n; i++) {
            int len1 = expend(str, i, i);
            int len2 = expend(str, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    public static int expend(char[] str, int L, int R) {
        int K = L, M = R;
        while (K >= 0 && M < str.length && K <= M && str[K] == str[M]) {
            K--;
            M++;
        }
        return M - K - 1;
    }

    static boolean f[][] = null;
    static String dp[][] = null;

    /*
    public static String longestPalindrome2(String s) {
        if (s .length() < 2)
            return s;
        char[] str = s.toCharArray();
        int n = str.length;
        int Left = 0, Rigth = n - 1;
        while (Left <= Rigth) {
            if (str[Left] == str[Rigth]) {
                Left++;
                Rigth--;
            }
        }
        Left--;
        Rigth++;
        if (Left == Rigth || Rigth - Left == 1)
            return s;
        dp = new String[n][n];
        f = new boolean[n][n];
        String ans = null;
        for (int i = 0; i < n; i++) {
            dp[i][i] = String.valueOf(s.charAt(i));
            f[i][i] = true;
            if (i < n - 1) {
                if (str[i] == str[i+1]) {
                    dp[i][i + 1] = String.valueOf(s.charAt(i)).repeat(2);
                    f[i][i + 1] = true;
                }
                else
                    dp[i][i+1] = dp[i][i];
                ans = dp[i][i + 1];
            }
        }
        for (int L = n - 3; L >= 0; L--) {
            for (int R = L + 2; R < n; R++) {
                if (dp[L][R] == null) {
                    if (L == R) {
                        return dp[0][n - 1];
                    }
                    //情况1：str[L], str[R]都要
                    if (str[L] == str[R] && f[L + 1][R - 1]) {
                        dp[L][R] = str[L] + dp[L + 1][R - 1] + str[L];
                        f[L][R] = true;
                        if (ans.length() < dp[L][R].length())
                            ans = dp[L][R];
                    }
                    //情况2：要str[L], 不要str[R]
                    else if (str[L] == str[R - 1] && f[L][R - 1]) {
                        dp[L][R] = dp[L][R - 1];
                        if (ans.length() < dp[L][R].length())
                            ans = dp[L][R];
                    }
                    //情况3：不要str[L], 要str[R]
                    else if (str[L + 1] == str[R] && f[L + 1][R]) {
                        dp[L][R] = dp[L + 1][R];
                        if (ans.length() < dp[L][R].length())
                            ans = dp[L][R];
                    }
                    //情况4：不要str[L], 不要str[R]
                    else {
                        dp[L][R] = dp[L + 1][R - 1];
                        if (ans.length() < dp[L][R].length())
                            ans = dp[L][R];
                    }
                }
            }
        }
        return ans;
    }
    */
}
