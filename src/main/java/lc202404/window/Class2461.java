package lc202404.window;

import java.util.HashMap;
import java.util.Map;

public class Class2461 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,5,4,2,9,9,9};
        System.out.println(maximumSubarraySum(nums, 3));
    }

    public static long maximumSubarraySum(int[] nums, int k) {
        int N = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        int l = 0, r = l;
        long ans = 0l, max = 0l;
        while (l <= r && r < N) {
            while (r < l + k && r < N) {
                map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);
                max += nums[r];
                r++;
            }
            if (map.size() == k) {
                ans = Math.max(ans, max);
            }
            max -= nums[l];
            if (map.getOrDefault(nums[l], 0) > 1) {
                map.put(nums[l], map.getOrDefault(nums[l], 0) - 1);
            } else {
                map.remove(nums[l]);
            }
            l++;
        }
        return ans;
    }


}
