package jisuanzhihun;

import java.util.Arrays;
import java.util.Comparator;

public class BW0330 {

    public static void main(String[] args) {

        int[] num = new int[]{1,2,32,21};
        System.out.println(minimumSubarrayLength(num, 55));
    }

    public static int minimumLevels(int[] possible) {
        int N = possible.length;
        int[] dp = new int[N];
        int[] dp2 = new int[N];
        first(possible, 0, 0, dp, dp2, 0);
        return 0;
    }

    static int min = Integer.MAX_VALUE;
    public static void first(int[] possible, int i, int k, int dp[], int dp2[], int res) {
        dp[k] = possible[i] == 1 ? dp[k - 1] + 1 : dp[k - 1] - 1;
        res++;
        int t = 0;
        for (int j = i + 1; j < possible.length; j++) {
            t += possible[i] == 1 ? 1 : -1;
        }
        if (dp[k] >= t) {
            min = Math.min(min, res);
        }
        if (dp[k] > dp2[k]) {

        }
        second(possible, i + 1, k, dp, dp2);
    }

    public static void second(int[] possible, int i, int k, int dp[], int dp2[]) {
        dp2[i] = possible[i] == 1 ? dp2[i - 1] + 1 : dp2[i - 1] - 1;
        first(possible, i + 1, k + 1, dp, dp2, 0);
    }

    public static int minimumSubarrayLength(int[] nums, int k) {
        int N = nums.length;
        int sum = 0, res = 0;
        int l = 0, r = 0, min = N + 1;
        int cnt[] = new int[32];
        while (l <= r && r < N) {
            int p = nums[r];
            sum |= p;
            res++;
            for (int i = 0; i < 32; i++) {
                if (((p >> i) & 1) == 1) {
                    cnt[i]++;
                }
            }
            if (sum >= k ) {
                min = Math.min(min, res);
                p = nums[l];
                for (int i = 0; i < 32; i++) {
                    if (((p >> i) & 1) == 1) {
                        cnt[i]--;
                        if (cnt[i] == 0) {
                            l++;
                            r = l;
                            res = 0;
                            sum = 0;
                        }
                    }
                }

            } else {
                r++;
            }
        }
        return sum <= k && min == N + 1 ? -1 : min;
    }

    public static int minimumSubarrayLength2(int[] nums, int k) {
        int N = nums.length;
        int sum = 0, res = 0;
        int l = 0, r = 0, min = N + 1;
        while (l <= r && r < N) {
            sum |= nums[r];
            res++;
            if (sum >= k ) {
                min = Math.min(min, res);
                l++;
                r = l;
                res = 0;
                sum = 0;
            } else {
                r++;
            }
        }
        return sum <= k && min == N + 1 ? -1 : min;
    }


}
