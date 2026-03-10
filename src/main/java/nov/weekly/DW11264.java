package nov.weekly;

public class DW11264 {

    public static void main(String[] args) {
        System.out.println(countPalindromes("103301"));
    }

    public static int countPalindromes3(String s) {
        int N = s.length();
        if (N < 5)
            return 0;
        if (N == 5) {
            int n = N / 2;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) != s.charAt(N - 1 - i))
                    return 0;
            }
            return 1;
        }
        return 0;
    }

    public static int countPalindromes(String s) {
        long right[] = new long[10], r[][] = new long[s.length()][100], count = 0;
        for (int i = s.length() - 1; i > 0; right[s.charAt(i--) - '0']++) {
            r[i - 1] = r[i].clone();
            for (int j = 0; j <= 9; j++) {
                r[i - 1][s.charAt(i) - '0' + 10 * j] = (r[i - 1][s.charAt(i) - '0' + 10 * j] + right[j]) % 1000000007;
            }
        }
        for (int i = 0; i <= 99; i++) {
            for (int j = 0, left[] = new int[10], l[] = new int[100]; j < s.length(); left[s.charAt(j++) - '0']++) {
                count = (count + l[i] * r[j][i]) % 1000000007;
                for (int k = 0; k <= 9; k++) {
                    l[s.charAt(j) - '0' + 10 * k] = (l[s.charAt(j) - '0' + 10 * k] + left[k]) % 1000000007;
                }
            }
        }
        return (int) count;
    }

    public int countPalindromes2(String s) {
        if (s.length() == 1)
            return 1;
        char[] arr = s.toCharArray();
        int n = arr.length;
        int ans = 0;
        int mod = 1000000007;
        boolean[][] dp = new boolean[n][n];
        String[][] str = new String[n][n];
        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
            ans += 1;
            str[i][i] = String.valueOf(s.charAt(i));
        }
        ans %= mod;
        for (int L = n - 3; L >= 0; L--) {
            for (int R = L + 2; R < n; R++) {
                str[L][R] = str[L - 1][R - 1];
            }
        }
        return ans;
    }
}
