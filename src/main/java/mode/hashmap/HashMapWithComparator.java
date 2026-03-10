package mode.hashmap;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class HashMapWithComparator {

    public static void mostFrequentEven(int[] nums) {
        Map<Integer, Integer> map = new TreeMap<>();
        for (int k : nums) {
            if (!map.containsKey(k)) {
                map.put(k, 1);
            } else {
                map.put(k, map.get(k) + 1);
            }
        }
    }

}

class MyComparator implements Comparator<Map.Entry<Integer, Integer>> {

    @Override
    public int compare(Map.Entry<Integer, Integer> o1, Map.Entry<Integer, Integer> o2) {
        return o1.getValue() != o2.getValue() ? o2.getValue() - o1.getValue() : o1.getKey() - o2.getKey();
    }
}