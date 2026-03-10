package lc202404;

import java.util.*;

public class Class2444 {

    public static void main(String[] args) {
        int []nums = new int[]{1,3,5,2,7,5};
        int minK = 1, maxK = 5;
        System.out.println(countSubarrays(nums, minK, maxK));
    }

    public static long countSubarrays(int[] nums, int minK, int maxK) {
        long ans = 0l;
        int N = nums.length;
        List<Integer> minList = new ArrayList<>();
        List<Integer> maxList = new ArrayList<>();
        List<Integer> borderList = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();
        List<Integer> boarderList = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            if (nums[i] < minK || nums[i] > maxK) {
                borderList.add(i);
                map.put(nums[i], borderList);
                boarderList.add(i);
            }
            if (nums[i] == maxK) {
                maxList.add(i);
                map.put(nums[i], maxList);
            }
            if (nums[i] == minK) {
                minList.add(i);
                map.put(nums[i], minList);
            }
        }
        if (minList.size() == 0 || maxList.size() == 0) return ans;
        return ans;
     }

     public static long getBorder(List<Integer> minList, List<Integer> maxList, List<Integer> boarderList) {
         long ans = 0l;
         int k = minList.get(0), p = maxList.get(0);
         int l = Math.min(k, p), r = Math.max(k, p);
         for (int i = 0, j = 0; i < minList.size() && j < maxList.size(); ) {
             for (int q = l; q <= r; q++) {
                 boolean f = true;
                 if (!boarderList.isEmpty()) {
                     if (boarderList.contains(q)) {
                         if (r == k) {
                             l = r;
                             j++;
                             r = maxList.get(j);
                         } else {
                             l = r;
                             i++;
                             r = minList.get(i);
                         }
                         f = false;
                         break;
                     }
                 }
                 if (f) {
                     ans += 1;
                     int m = boarderList.size() - 1;
                     int L = 0;
                     while (m >= 0) {
                         if (boarderList.get(m) < l) {
                             L = boarderList.get(m);
                             break;
                         }
                         m--;
                     }
                 }
             }
         }
         return 0l;
     }
}
