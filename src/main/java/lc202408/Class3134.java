package lc202408;

import java.util.*;

public class Class3134 {

    public static void main(String[] args) {
        int[] nums = new int[]{3,4,3,4,5};
        System.out.println(medianOfUniquenessArray(nums));
    }

    public static int medianOfUniquenessArray(int[] nums) {
        int N = nums.length;
        List<Integer> list = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        Map<Integer, Integer> cntMap = new HashMap<>();
        int l = 0, r = 0;
        for (r = 0; r < N; r++) {
            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);
            cntMap.put(r, map.keySet().size());
            l = r;
            while (l >= 0) {
                if (l - 1 >= 0 && l <= r) {
                    list.add(cntMap.get(r) - cntMap.get(l - 1));
                } else {
                    list.add(cntMap.get(r));
                }
                l--;
            }
        }
        Collections.sort(list);
        for (int k : list) System.out.print(k + " ");
        System.out.println();
        int M = list.size();
        return list.get(M / 2);
    }
}
