package jisuanzhihun;

import java.util.*;

public class Class2386 {

    public static void main(String[] args) {
        int nums[] = {2,4,-2}, k = 5;
        System.out.println(kSum(nums, k));
    }

    public static long kSum(int[] nums, int k) {
        int N = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        long max = 0;
        PriorityQueue<Integer> nag = new PriorityQueue<>((a, b) -> b - a);
        PriorityQueue<Integer> pos = new PriorityQueue<>();
        for (int i = 0; i < N; i++) {
            int t = nums[i];
            map.put(t, i);
            if (t >= 0) {
                max += t;
                pos.add(t);
            } else {
                nag.add(t);
            }
        }
        long ans = max;
        while (k > 0) {
            int n = 0, p = 0;
            if (!nag.isEmpty()) n = nag.poll();
            if (!pos.isEmpty()) p = pos.poll();
            if (n + p == 0) {
                ans -= p;
                k -= 2;
            } else if (n + p < 0) {
                ans -= p;
            } else {
                ans += n;
            }
            k--;
        }
        return ans;
    }

}
