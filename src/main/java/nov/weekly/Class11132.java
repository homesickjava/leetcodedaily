package nov.weekly;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Class11132 {

    public static void main(String[] args) {
        int nums[] = new int[]{3,6,2,7,1};
        System.out.println(subarrayLCM2(nums, 6));
    }

    public static int subarrayLCM(int[] nums, int k) {
        int n = nums.length;
        int [][]dp = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                dp[i][j] = (nums[j] % k == 0 || k % nums[j] == 0) ? dp[i][j-1] + 1 : dp[i][j-1];
            }
        }
        return 0;
    }

    public static int subarrayLCM2(int[] nums, int k) {
        int ans = 0;
        int n = nums.length;
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (nums[i] % k == 0) {
                list.add(i);
                ans++;
            }
        }
        for (int i = 0; i < list.size(); i++) {
            int L = list.get(i), R = L;
            while (L >= 0 && L <= R && R < n) {
                if (nums[L] % k == 0 || k % nums[L] == 0) {
                    if (L > 0)
                        L--;
                    else
                        R++;
                }
            }
            int len = R - L + 1;
            int g = Math.abs(list.get(i) - L + 1);
            while (g <= len) {
                ans += fac(len) / fac(len - g);
                g++;
            }
        }
        return ans;
    }

    public static int fac(int n) {
        int sum = 1;
        while (n > 0) {
            sum = sum * n--;
        }
        return sum;
    }
}
