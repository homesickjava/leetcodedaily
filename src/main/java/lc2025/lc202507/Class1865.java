package lc2025.lc202507;

import java.util.HashMap;
import java.util.Set;


 class FindSumPairs {

     int[] nums1;
     int[] nums2;
     HashMap<Integer, Integer> map1;
     HashMap<Integer, Integer> map2;

     public FindSumPairs(int[] nums1, int[] nums2) {
         this.nums1 = nums1;
         this.nums2 = nums2;
         map1 = new HashMap<>();
         map2 = new HashMap<>();
         for (int i = 0; i < nums1.length; i++) {
            map1.put(nums1[i], map1.getOrDefault(nums1[i], 0) + 1);
         }
         for (int i = 0; i < nums2.length; i++) {
            map2.put(nums2[i], map2.getOrDefault(nums2[i], 0) + 1);
         }
     }

     public void add(int index, int val) {
         int tmp = map2.get(nums2[index]);
         if (tmp <= 1) map2.remove(nums2[index]);
         else map2.put(nums2[index], tmp - 1);
         nums2[index] += val;
         map2.put(nums2[index], map2.getOrDefault(nums2[index], 0) + 1);
     }

     public int count(int tot) {
         int cnt = 0;
         if (nums1.length > nums2.length) {
             Set<Integer> key2 = map2.keySet();
             for (int k : key2) {
                 if (map1.containsKey(tot - k)) {
                     cnt += map2.get(k) * map1.get(tot - k);
                 }
             }
         } else {
             Set<Integer> key1 = map1.keySet();
             for (int k : key1) {
                 if (map2.containsKey(tot - k)) {
                     cnt += map1.get(k) * map2.get(tot - k);
                 }
             }
         }
         return cnt;
     }
 }
