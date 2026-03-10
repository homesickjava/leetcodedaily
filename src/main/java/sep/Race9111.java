package sep;

import java.util.*;

public class Race9111 {

    public static void main(String[] args) {
        int nums[] = new int[]{8267,8727,2649,7359,2142,7824,7399,3424,8868,476,9769,4631,6631,4205,9178,7920,4748,5523,74,5550,516,6448,3475,7867,7041,5896,4382,2066,8101,674,67,9311,4308,1693,4586,3959,2973,2158,5067,9060,2988,1147,1746,9722,8550,9126,3029,1677,4154,5473,6589,5381,1486,8699,792,8349,6773,496,4505,6163,6843,1232,4809,4432,6251,7658,4949,1419,7005,3815,6295,4635,7785,4891,6941,6952,7218,134,2718,7409,9551};
        System.out.println(mostFrequentEven(nums));
    }

    public static int mostFrequentEven(int[] nums) {
        Arrays.sort(nums);
        Map<Integer, Integer> map = new TreeMap<>();
        for (int k : nums) {
            if (k % 2 == 0) {
                if (!map.containsKey(k)) {
                    map.put(k, 1);
                } else {
                    map.put(k, map.get(k) + 1);
                }
            }
        }
        Map<Integer, Integer> finalMap = new LinkedHashMap<>();
        map.entrySet().stream()
                .sorted(new MyComparator())
                .forEachOrdered(e->finalMap.put(e.getKey(), e.getValue()));
        int ans = -1;
        int res = 0;
        for (int k : finalMap.keySet()) {
            if (res >= finalMap.get(k)) {
                return ans;
            }
            res = finalMap.get(k);
            ans = k;
        }
        return ans;
    }

    static class MyComparator implements Comparator<Map.Entry<Integer, Integer>> {

        @Override
        public int compare(Map.Entry<Integer, Integer> o1, Map.Entry<Integer, Integer> o2) {
            return o1.getValue() != o2.getValue() ? o2.getValue() - o1.getValue() : o1.getKey() - o2.getKey();
        }
    }
}






