package lc202404.window;

import java.util.*;

public class Class2841 {

    public static void main(String[] args) {
        int[] arr = new int[]{1,1,4,2};
        List<Integer> list = new ArrayList<>();
        for (int k :arr) list.add(k);
        System.out.println(maxSum(list, 2,2));
    }

    public static long maxSum(List<Integer> nums, int m, int k) {
        int l = 0, r = l, N = nums.size();
        long ans = 0l, max = 0l;
        Map<Integer, Integer> map = new HashMap<>();
        while (l <= r && r < N) {
            while (r < l + k && r < N) {
                map.put(nums.get(r), map.getOrDefault(nums.get(r), 0) + 1);
                ans += nums.get(r);
                r++;
            }
            int left = nums.get(l);
            if (m <= map.keySet().size()) {
                max = Math.max(ans, max);
            }
            ans -= left;
            if (map.getOrDefault(left, 0) > 1) {
                map.put(left, map.getOrDefault(left, 0) - 1);
            } else {
                map.remove(left);
            }
            l++;
        }
        return max;
    }


}
