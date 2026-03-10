package dec;


import java.util.Arrays;
import java.util.Map;

public class Class402 {

    public static void main(String[] args) {
        System.out.println(removeKdigits4("10200", 1));
    }


    public static String removeKdigits4(String num, int k) {
        int n = num.length();
        int len = n - k;
        return null;
    }

    class Obj {
        int value;
    }

    //======================方法一：递归=========================
    public static String removeKdigits(String num, int k) {
        char arr[] = num.toCharArray();
        String ans = process2(arr, 0, k, new StringBuilder());
        if (ans.equals("")) return "0";
        else if (ans.equals("0")) return ans;
        else if (ans.startsWith("0")) {
            int i = 0;
            while (i < ans.length() && ans.charAt(i) == '0') i++;
            return i == ans.length() ? "0" : ans.substring(i);
        }
        return ans;
    }

    public static String process2(char arr[], int i, int k, StringBuilder sb) {
        if (k == 0) {
            String s = sb.toString() + String.valueOf(arr).substring(i);
            return s;
        }
        else if (arr.length - i == k) {
            String s = sb.toString();
            sb.delete(0, sb.length());
            return s;
        }
        String s1 = process2(arr, i + 1, k - 1, sb);
        String s2 = arr[i] + process2(arr, i + 1, k, sb);
        return s1.compareTo(s2) <= 0 ? s1 : s2;
    }
    //======================方法一：递归=========================


    //======================方法二：dp=========================
    public static String removeKdigits2(String num, int k) {
        int n = num.length();
        if (n == k) return "0";
        String [][]dp = new String[n + 1][k + 1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], "");
        }
        dp[k - 1][0] = num.substring(k);
        dp[n - k][k] = num.substring(0, n - k);
        for (int i = 0; i <= n; i++) {
            if (i <= n - 1 - k)
                dp[i][k] = num.substring(0, i + 1);
            else
                dp[i][k] = dp[i - 1][k];
        }
        for (int i = 1; i <= n; i++) {
            for (int j = k - 1; j >= 0; j--) {
                if (k - j > i) continue;
                String s1 = dp[i - 1][j + 1];
                String s2 = dp[i - 1][j].length() == n - k ? dp[i - 1][j] : dp[i - 1][j] + num.charAt(i);
                if (j == 0 && s1.length() + (n - 1 - i) == n - k)
                    s1 = dp[i - 1][j + 1] + num.substring(i + 1);
                if (s1.compareTo(s2) <= 0)
                    dp[i][j] = s1;
                else
                    dp[i][j] = s2;
            }
        }
        String ans = dp[n][0];
        if (ans.equals("0")) return ans;
        else if (ans.startsWith("0")) {
            int i = 0;
            while (i < ans.length() && ans.charAt(i) == '0') i++;
            return i == ans.length() ? "0" : ans.substring(i);
        }
        return ans;
    }
    //======================方法二：dp=========================

    //======================方法二：dp，状态压缩=========================
    public static String removeKdigits3(String num, int k) {
        int n = num.length();
        if (n == k) return "0";
        String []dp = new String[n + 1];
        String []dp2 = new String[n + 1];
        Arrays.fill(dp2, "");
        dp[k - 1] = num.substring(k);
        for (int i = 0; i <= n - 1 - k; i++) {
            dp[i] = num.substring(0, i + 1);
        }
        String dpPre = "";
        outer:
        for (int j = k - 1; j >= 0; j--) {
            for (int i = 1; i < n - j && k - j > i; i++) {
                String s1 = dp[i - 1];
                String s2 = dp2[i - 1].length() == n - k ? dp2[i - 1] : dp2[i - 1] + num.charAt(i);
                if (j == 0 && dp[i - 1].length() + (n - 1 - i) == n - k)
                    s1 = dp[i - 1] + num.substring(i + 1);
                if (s1.compareTo(s2) <= 0)
                    dp2[i] = s1;
                else
                    dp2[i] = s2;
                dpPre = dp2[i];
            }
            dp = Arrays.copyOf(dp2, dp2.length);
            Arrays.fill(dp2, "");
        }
        String ans = dpPre;
        if (ans.equals("0")) return ans;
        else if (ans.startsWith("0")) {
            int i = 0;
            while (i < ans.length() && ans.charAt(i) == '0') i++;
            return i == ans.length() ? "0" : ans.substring(i);
        }
        return ans;
    }
    //======================方法二：dp，状态压缩=========================


}
