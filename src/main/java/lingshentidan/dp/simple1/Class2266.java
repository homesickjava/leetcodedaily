package lingshentidan.dp.simple1;

import java.util.HashMap;
import java.util.Map;

public class Class2266 {

    public static void main(String[] args) {
        System.out.println(countTexts("2222"));
    }

    public static int countTexts(String pressedKeys) {
        int MOD = 1000000007;
        long ans = 0l;
        int N = pressedKeys.length();
        int[][] dp = new int[10][N + 1];
        for (int i = 2; i <= 9; i++) {
            dp[i][0] = 1;
            dp[i][1] = 1;
            for (int j = 2; j < 5; j++) {
                if (i == 7 || (i != 7 && j < 4)) {
                    dp[i][j] = dp[i][j - 1] << 1;
                }
            }
        }
        char[] arr = pressedKeys.toCharArray();
        int[] res = new int[N + 1];
        res[0] = 1;
        for (int i = 1; i < arr.length; i++) {
            int t = arr[i] - '0';
            if (arr[i] == arr[i - 1]) {
                res[i] = (dp[t][1] + res[i - 1]) % MOD;
            }
            if (i - 2 >= 0 &&
                    arr[i] == arr[i - 1] && arr[i] == arr[i - 2]) {
                res[i] = (dp[t][2] + res[i - 2]) % MOD;
            }
            if (i - 3 >= 0 &&
                    arr[i] == arr[i - 1] && arr[i] == arr[i - 2] && arr[i] == arr[i - 3]) {
                res[i] = (dp[t][3] + res[i - 3]) % MOD;
            }
            if (arr[i] == '7' && i - 4 >= 0 &&
                    arr[i] == arr[i - 1] && arr[i] == arr[i - 2] && arr[i] == arr[i - 3] && arr[i] == arr[i - 4]) {
                res[i] = (dp[t][4] + res[i - 4]) % MOD;
            }
            if (arr[i] != arr[i - 1]){
                res[i] = res[i - 1];
            }
        }
        return (int) res[N - 1];
    }

}
