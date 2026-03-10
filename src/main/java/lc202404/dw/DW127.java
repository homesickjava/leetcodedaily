package lc202404.dw;

import java.util.Arrays;

public class DW127 {

    public static void main(String[] args) {
//        int nums[] = new int[]{1,2};
//        System.out.println(minimumSubarrayLength(nums, 0));
        int []nums = { 1,2,3,4};
        int k = 3;
        System.out.println(sumOfPowers(nums, k));
    }

    static long ans = 0l;
    static int MOD = 1000000007;
    public static int sumOfPowers(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            ans += process(nums, 0,1, k, Integer.MAX_VALUE);
        }
        return (int) (ans % MOD);
    }

    public static int process(int[] nums, int i, int t, int k, int min) {
        if (t == k) {
            return Math.min(min, Math.abs(nums[i] - nums[i - 1])) % MOD;
        }
        //1. Òª i
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
        if (i >= 1) {
            min1 = process(nums, i + 1, t + 1, k, Math.min(min, Math.abs(nums[i] - nums[i - 1])));
        }
        //2. ²»Òª i
        min2 = process(nums, i + 1, t + 1, k, min);
        return Math.min(min1, min2);
    }

    public static int minimumSubarrayLength(int[] nums, int k) {
        int n = nums.length;
        int sum = 0, ans = Integer.MAX_VALUE;
        if (k == 0) return 1;
        for (int i = 0; i < n; i++) {
            sum |= nums[i];
            if (sum >= k) {
                int start = i;
                sum = 0;
                while ((sum | nums[start]) < k) {
                    sum |= nums[start--];
                }
                ans = Math.min(ans, i - start + 1);
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    public static int minimumSubarrayLength2(int[] nums, int k) {
        int n = nums.length;
        int cnt[] = new int[32];
        int l = 0, r = l, ans = Integer.MAX_VALUE;
        int or = nums[r];
        while (l <= r && r < n) {
            String s = null;
            boolean f = false;
            while (r < n && or < k) {
                f = true;
                or |= nums[r];
                s = Integer.toBinaryString(nums[r]);
                s = "0".repeat(32 - s.length()) + s;
                for (int i = 0; i < 32; i++) {
                    cnt[i] += s.charAt(i) - '0';
                }
                r++;
            }
            while (l <= r && r <= n && or >= k) {
                ans = f ? Math.min(ans, r - l) : Math.min(ans, r - l + 1);
                s = Integer.toBinaryString(nums[l]);
                s = "0".repeat(32 - s.length()) + s;
                System.out.println("222");
                for (int i = 0; i < 32; i++) {
                    cnt[i] -= s.charAt(i) - '0';
                }
                l++;
                int q = 0;
                for (int i = 0; i < 32; i++) {
                    if (cnt[i] > 0) {
                        q |= (1 << (32 - 1 - i));
                    }
                }
                or = q;
                if (l <= r && or >= k) {
                    ans = f ? Math.min(ans, r - l) : Math.min(ans, r - l + 1);
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

}
