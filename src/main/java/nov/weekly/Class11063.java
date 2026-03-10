package nov.weekly;

import java.util.Arrays;
import java.util.PriorityQueue;

public class Class11063 {

    public static void main(String[] args) {
        int nums[] = new int[]{17,12,10,2,7,2,11,20,8};
        System.out.println(totalCost(nums, 3, 4));
    }

    public static long totalCost(int[] costs, int k, int candidates) {
        PriorityQueue<Integer> firstHeap = new PriorityQueue<>();
        PriorityQueue<Integer> lastHeap = new PriorityQueue<>();
        int l = 0, r = costs.length - 1;
        long ans = 0l;
        while (k > 0) {
            while (l <= r && firstHeap.size() < candidates) {
                firstHeap.offer(costs[l++]);
            }
            while (l <= r && lastHeap.size() < candidates) {
                lastHeap.offer(costs[r--]);
            }
            if (!firstHeap.isEmpty() && !lastHeap.isEmpty()) {
                ans += firstHeap.peek() <= lastHeap.peek() ? firstHeap.poll() : lastHeap.poll();
            } else if (firstHeap.isEmpty()) {
                ans += lastHeap.poll();
            } else {
                ans += firstHeap.poll();
            }
            k--;
        }
        return ans;
    }

    public static long totalCost2(int[] costs, int k, int candidates) {
        int n = costs.length;
        Integer idx[] = new Integer[n];
        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a, b) -> costs[a] - costs[b]);
        long total = 0l;
        int i = 0;
        int count = 0;
        while (count < k) {
            if (idx[i] >= 0 && idx[i] - 0 <= candidates || n - idx[i] <= candidates) {
                total += costs[idx[i]];
                int j = 0;
                Integer[] idx0 = Arrays.copyOfRange(idx, i, i+1);
                while (j < n -1) {
                    if (idx[j] > idx0[0]) {
                        idx[j]--;
                    }
                    costs[idx[j]] = costs[++idx[j]];
                    idx[j] = idx[j + 1];
                    j++;
                }
                costs[j] = -1;
                n--;
                idx[j] = -1;
                count++;
                i = 0;
            } else {
                i++;
            }
        }
        return total;
    }

}
