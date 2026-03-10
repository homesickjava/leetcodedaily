package dec.zuoshen.c202211MonW5;

import java.util.Arrays;

/**
 * 力扣题 ： 891
 * https://leetcode.cn/problems/sum-of-subsequence-widths/description/
 */
public class C202211MonW5_3 {

    public static void main(String[] args) {
        //21,100,42,23,56,64,43,95,76,84,79,89,4,16,94,16,77,92,9,30,13
        int nums[] = new int[]{21,100,42,23,56,64,43,95,76,84,79,89,4,16,94,16,77,92,9,30,13, 5,69,89,92,31,16,25,45,63,40,16,56,24,40,75,82,40,12,50,62,92,44,67,38,92,22,91,24,26};
//        int nums[] = new int[]{2,1,3,5,6,8};
        System.out.println(sumSubseqWidths3(nums));
    }

    public static int sumSubseqWidths3(int[] nums) {
        Arrays.sort(nums);
        int mod = 1000000007;
        int n = nums.length;
        long A = 0;
        long B = 0;
        long ans = 0;
        long C = 1;
        long D = C;
        for (int i = 1; i < n; i++) {
            A = (nums[i] * D) % mod;
            B = (B * 2 + nums[i - 1]) % mod;
            ans = (ans + A - B + mod) % mod;
            C = (C * 2) % mod;
            D = (D + C) % mod;
        }
        return (int)ans;
    }

    public static int sumSubseqWidths(int[] nums) {
        Arrays.sort(nums);
        long res = 0l;
        int mod = 1000000007;
        int pow2 = 0;
        int rightp = 0;
        for (int i = 1; i < nums.length; i++) {
            pow2 += (int)Math.pow(2, i - 1);
            res += nums[i] * pow2 % mod;
            if (rightp == 0)
                rightp = nums[i - 1] * pow2 % mod;
            else {
                rightp *= 2;
                rightp += nums[i - 1] % mod;
            }
            res -= rightp;
        }
        return (int)res;
    }


    /**
     * 左神的代码
     */
    public static int sumSubseqWidths2(int[] nums) {
        Arrays.sort(nums);
        int mod = 1000000007;
        long ans = 0;
        long A = 0;
        long B = 0;
        long C = 1;
        long D = C;
        for (int i = 1; i < nums.length; i++) {
            A = (D * nums[i]) % mod;
            B = (B * 2 + nums[i - 1]) % mod;
            ans = (ans + A - B + mod) % mod;
            C = (C * 2) % mod;
            D = (D + C) % mod;
        }
        return (int)(ans);
    }
}
