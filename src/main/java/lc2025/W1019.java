package lc2025;

import java.util.*;

public class W1019 {

    public static void main(String[] args) {
        int nums[] = new int[]{8,2,3,4,6};
        System.out.println(missingMultiple(nums,2));
    }

    public static int missingMultiple(int[] nums, int k) {
        Arrays.sort(nums);
        int N = nums.length, M = nums[N - 1];
        Set<Integer> set = new HashSet<>();
        for (int p : nums) set.add(p);
        for (int i = 1, pointer = 0; i <= M / k && pointer < N; i++) {
            if (!set.contains(k * i)) {
                return k * i;
            }
            while (pointer < N && nums[pointer] < k * i) pointer++;
        }
        return (M/k + 1) * k;
    }

    public static int longestBalanced(int[] nums) {
        int N = nums.length;
        dp = new int[N];
        dp[0] = 0;
        dp[1] = (nums[0] + nums[1]) % 2 == 1 ? 2 : 0;
        for (int i = 0; i < 2; i++) {
            if (nums[i] % 2 == 0) cnt1++;
            else cnt2++;
            set.add(nums[i]);
        }
        return process(nums, 2);
    }

    static int cnt1 = 0, cnt2 = 0;
    static int []dp;
    static Set<Integer> set = new HashSet<>();

    public static int process(int[] nums, int i) {
        if (i >= nums.length) return 0;
        if (set.contains(nums[i])) {
            dp[i] = dp[i - 1] + 1;
        } else {

        }
        return 0;
    }

    public String lexGreaterPermutation(String s, String target) {
        return "";
    }

    public static int longestBalanced2(int[] nums) {
        return 0;
    }

}
