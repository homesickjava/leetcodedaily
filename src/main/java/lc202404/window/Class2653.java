package lc202404.window;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Class2653 {

    public static void main(String[] args) {
        int nums[] = new int[]{-30,-17,23,35};
        int[] ans = getSubarrayBeauty(nums, 3, 1);
        for (int k : ans)
            System.out.println(k);
    }

    public static int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int N = nums.length;
        int ans[] = new int[N - k + 1];
        Arrays.fill(ans, Integer.MAX_VALUE);
        int l = 0, r = l, id = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        Map<Integer, Integer> map = new HashMap<>();
        while (l <= r && r < N) {
            while (r < l + k) {
                map.put(r, nums[r]);
                if (pq.size() >= x) {
                    if (pq.peek() > nums[r]) {
                        pq.poll();
                    }
                    ans[id] = Math.min(Math.min(ans[id], 0), pq.peek());
                }
                pq.add(nums[r]);
                r++;
            }
            pq.remove(map.get(l));
            l++;
            id++;
        }
        return ans;
    }

}
