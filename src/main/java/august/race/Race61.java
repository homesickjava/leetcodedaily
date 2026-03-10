package august.race;

import java.util.*;

public class Race61 {

    public static void main(String[] args) {
        int [][]items1 = new int[][]{{1,3},{2,2}};
        int [][]items2 = new int[][]{{7,1},{2,2},{1,4}};
        List<List<Integer>> ans = mergeSimilarItems(items1, items2);
        for (int i = 0; i < ans.size(); i++) {
            System.out.println(ans.get(i).get(0) + "  " + ans.get(i).get(1));
        }
    }

    public static List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        List<List<Integer>> ans = new ArrayList<>();
        int m = items1.length;
        int n = items2.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < m; i++) {
            map.put(items1[i][0], items1[i][1]);
        }
        for (int j = 0; j < n; j++) {
            if (!map.containsKey(items2[j][0])) {
                map.put(items2[j][0], items2[j][1]);
            } else {
                map.put(items2[j][0], map.get(items2[j][0]) + items2[j][1]);
            }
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
