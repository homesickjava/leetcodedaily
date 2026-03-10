package dec.daily;

import java.util.Arrays;
import java.util.Set;

public class Class1799 {

    public int maxScore(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        return n;
    }

    public static int process(int[] nums, int i, int j, Set<Integer> set, int res) {
        if (set.size() + 2 == nums.length) {
            return res + gcd(nums[i], nums[j]);
        }
        if (i < j && j < nums.length && !set.contains(i) && set.contains(j)) {
            set.add(i); set.add(j);
            int ans1 = gcd(nums[i], nums[j]) + process(nums, i + 1, j + 1, set, res);
            int ans2 = gcd(nums[i], nums[j + 1]) + process(nums, i, j + 1, set, res);
            int ans3 = gcd(nums[i + 1], nums[j]) + process(nums, i + 1, j, set, res);
        }
        return 0;
    }

    public static int gcd(int m, int n) {
        return n == 0 ? m : gcd(n, m % n);
    }

}
