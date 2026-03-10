package jisuanzhihun;

/**
 * 给你一个整数数组 nums 以及两个整数 lower 和 upper 。求数组中，值位于范围 [lower, upper]
 * （包含 lower 和 upper）之内的 区间和的个数 。
 *
 * 区间和 S(i, j) 表示在 nums 中，位置从 i 到 j 的元素之和，包含 i 和 j (i ≤ j)。
 */
public class Class327 {

    public static void main(String[] args) {
        int nums[] = new int[]{-2147483647,0,-2147483647,2147483647};
        int lower = -564, uppser = 3864;
        System.out.println(countRangeSum(nums, lower, uppser));
    }

    //双循环 O(N^2) 超时
    public static int countRangeSum1(int[] nums, int lower, int upper) {
        int ans = 0;
        int N = nums.length;
        int l = 0, r = l;
        long sum = 0;
        while (l <= r && l < N) {
            while (r < N) {
                sum += nums[r];
                if (sum >= lower && sum <= upper) {
                    ans++;
                }
                r++;
            }
            l++;
            r = l;
            sum = 0;
        }
        return ans;
    }

    //分治
    public static int countRangeSum(int[] nums, int lower, int upper) {
        return 0;
    }

}
