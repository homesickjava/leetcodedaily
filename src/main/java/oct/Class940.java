package oct;

import java.util.*;

public class Class940 {

    public static void main(String[] args) {
        System.out.println(distinctSubseqII2("aba"));
    }

    private static final long MOD = (long)1e9 + 7;

    /*
    public static int distinctSubseqII(String s) {
        var n = s.length();
        var f = new long[n][26];
        f[0][s.charAt(0) - 'a'] = 1;
        for (int i = 1; i < n; i++) {
            f[i] = f[i - 1].clone();
            f[i][s.charAt(i) - 'a'] = (1 + Arrays.stream(f[i - 1]).sum()) % MOD;
        }
        return (int)(Arrays.stream(f[n - 1]).sum() % MOD);
    }
    */

    public static int distinctSubseqII2(String s) {
        char arr[] = s.toCharArray();
        int n = arr.length;
        if (s == null || n == 0) {
            return 0;
        }
        int mod = 1000000007;
        HashSet<String> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            process(arr, i, set);
        }
        int ans = set.size();
        return ans % mod;
    }

    public static void process(char arr[], int i, Set<String> set) {
        if (i == 0) {
            set.add(String.valueOf(arr[i]));
        }
        if (i == 1) {
            set.add(String.valueOf(arr[i]));
            set.add(String.valueOf(arr[0]));
            set.add(""+arr[0]+arr[i]);
        }
        int j = 0;
        while (j <= i) {
            process(arr, j++, set);
        }
    }

}
