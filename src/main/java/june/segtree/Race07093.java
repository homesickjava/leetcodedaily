package june.segtree;

import java.util.*;

public class Race07093 {

    public static void main(String[] args) {
        int arr1[] = new int[]{10,10,10,11,5};
        int arr2[] = new int[]{1,0,6,6,1};
        System.out.println(minSumSquareDiff2(arr1, arr2, 11, 27));
    }

    public static long minSumSquareDiff2(int[] nums1, int[] nums2, int k1, int k2) {
        PriorityQueue<Integer> pqueue = new PriorityQueue<>((a,b) -> b - a);
        for (int i = 0; i < nums1.length; i++) {
            pqueue.add(Math.abs(nums1[i] - nums2[i]));
        }
        int sum = k1 + k2;
        while (sum > 0) {
            int v = pqueue.poll();
            if (v == 0) break;

            int avg = 0;
            for (int i : pqueue)
                avg += pqueue.peek();
            avg = avg / pqueue.size();

            v -= avg;
            pqueue.add(v);
            sum -= v;
        }
        long ans = 0l;
        while (!pqueue.isEmpty())
            ans += Math.pow(pqueue.poll(), 2);
        return ans;
    }

    public static long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        Map<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < nums1.length; i++) {
            map.put(i, Math.abs(nums1[i] - nums2[i]));
        }

        while (k1>0 || k2 > 0) {
            int max = getMax(map);
            int k = maxKey(map,max);
            if (max==0)
                break;
            while (k1 > 0 && Math.abs(nums1[k] - nums2[k]) >= max) {
                if (nums1[k] > nums2[k]) {
                    nums1[k]--;
                    k1--;
                } else {
                    nums1[k]++;
                    k1--;
                }
                map.put(k, Math.abs(nums1[k] - nums2[k]));
            }
            max = getMax(map);
            k = maxKey(map,max);
            while (k2 > 0 && Math.abs(nums1[k] - nums2[k]) >= max) {
                if (nums1[k] > nums2[k]) {
                    nums2[k]++;
                    k2--;
                } else {
                    nums2[k]--;
                    k2--;
                }
                map.put(k, Math.abs(nums1[k] - nums2[k]));
            }
        }

        long ans = 0l;
        for (int k : map.keySet())
            ans += Math.pow(map.get(k), 2);
        return ans;
    }

    public static int getMax(Map<Integer, Integer> map) {
        int max = 0;
        for (int v : map.values()) {
            max = Math.max(v, max);
        }
        return max;
    }

    public static int maxKey(Map<Integer, Integer> map, int max) {
        for (int k : map.keySet()) {
            if (map.get(k) == max) {
                return k;
            }
        }
        return -1;
    }
}
