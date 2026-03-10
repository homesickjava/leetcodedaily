package mode.hashmap;

import java.util.*;

public class HashMapOrdering {

    public static List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        List<List<Integer>> ans = new ArrayList<>();
        int m = items1.length;
        int n = items2.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < m; i++) {
            map.put(items1[i][0], items1[i][1]);
        }
        Map<Integer, Integer> finalMap = new LinkedHashMap<>();
        map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByKey())
                .forEachOrdered(e->finalMap.put(e.getKey(), e.getValue()));
        for (int k : finalMap.keySet()) {
            List<Integer> li = new ArrayList<>();
            li.add(k);
            li.add(map.get(k));
            ans.add(li);
        }
        return ans;
    }


}
