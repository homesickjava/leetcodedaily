package august.daily;

import java.util.*;

public class Class1282 {

    public static void main(String[] args) {
        int []groupsize = new int[]{3,3,3,3,3,1,3};
        List<List<Integer>> ans = groupThePeople(groupsize);
        for (List<Integer> li : ans) {
            for (int k : li) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }

    /**
     * 官方题解
     * 执行用时：
     * 7 ms
     * , 在所有 Java 提交中击败了
     * 41.16%
     * 的用户
     */
    public static List<List<Integer>> groupThePeople(int[] groupSizes) {
        if (groupSizes == null || groupSizes.length == 0)
            return null;
        List<List<Integer>> ans = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();
        int ansSize = 0;
        int n = groupSizes.length;
        for (int i = 0; i < n; i++) {
            int gr = groupSizes[i];
            map.putIfAbsent(gr, new ArrayList<>());
            map.get(gr).add(i);
        }
        for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
            int size = entry.getKey();
            int count = map.get(size).size();
            int num = count / size;
            for (int i = 0; i < num; i++) {
                List<Integer> li = new ArrayList<>();
                int start = i * size;
                for (int j = start; j < size*(i+1); j++) {
                    li.add(map.get(size).get(j));
                }
                ans.add(li);
            }
        }
        return ans;
    }


    /**
     * 我的解答
     * 执行用时：
     * 11 ms
     * , 在所有 Java 提交中击败了
     * 8.54%
     * 的用户
     */
    public static List<List<Integer>> groupThePeople2(int[] groupSizes) {
        if (groupSizes == null || groupSizes.length == 0)
            return null;
        List<List<Integer>> ans = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();
        int ansSize = 0;
        int n = groupSizes.length;
        while (ansSize < n) {
            for (int i = 0; i < n; i++) {
                int gr = groupSizes[i];
                if (!map.containsKey(gr)) {
                    map.put(gr, new ArrayList<>());
                    map.get(gr).add(i);
                } else {
                    if (groupSizes[i] == gr) {
                        if (map.get(gr).size() == groupSizes[i]) {
                            List<Integer> li = new ArrayList<>();
                            for (int v : map.get(gr)) {
                                li.add(v);
                            }
                            ans.add(li);
                            ansSize += map.get(gr).size();
                            map.get(gr).clear();
                            map.get(gr).add(i);
                        } else {
                            map.get(gr).add(i);
                        }
                    }
                }
            }
            for (int k : map.keySet()) {
                ans.add(map.get(k));
                ansSize += map.get(k).size();
            }
        }
        return ans;
    }
}
