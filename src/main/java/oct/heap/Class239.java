package oct.heap;

import java.util.*;

public class Class239 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,-1};
        int ans[] = maxSlidingWindow(nums, 1);
        for (int k : ans)
            System.out.println(k);
    }

    // 1,3,-1,-3,5,3,6,7
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (k == 0 || nums == null || nums.length == 0)
            return null;
        if (k == 1)
            return nums;
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i])) {
                map.put(nums[i], i);
            }
        }
        PriorityQueue<Integer> queue = new PriorityQueue<>((a,b)->b-a);
        for (int i = 0; i < k; i++) {
            queue.add(nums[i]);
        }
        int help[] = new int[n - k + 1];
        help[0] = queue.peek();
        int maxidx = map.get(help[0]);
        for (int i = k; i < n; i++) {
            if (i - maxidx < k) {
                help[i - k + 1] = Math.max(nums[i], help[i - k]);
            } else {

            }
        }
        return help;
    }



    public static int[] maxSlidingWindow2(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i]))
                map.put(nums[i], i);
        }
        PriorityQueue<Integer> queue = new PriorityQueue<>(k, (a,b)->b-a);
        for (int i = 0; i < k; i++) {
            queue.add(nums[i]);
        }
        ans[0] = queue.peek();
        queue.remove(nums[0]);
        int j = 1;
        for (int i = 1; i <= n - k; i++) {
            queue.add(nums[i+k-1]);
            ans[i] = queue.peek();
            queue.remove(nums[i]);
        }
        return ans;
    }

}
