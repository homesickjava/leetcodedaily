package j202308.hwod;

import java.util.*;

public class Class1462 {

    public static void main(String[] args) {
        int numCourses = 13,
                prerequisites[][] = {{2,1},{2,7},{2,0},{2,10},{2,11},{1,7},{1,0},{1,9},{1,4},{1,11},{7,3},{7,9},{7,4},{7,11},{7,8},{3,6},
                        {3,12},{3,5},{6,10},{6,8},{0,4},{12,9},{12,8},{9,4},{9,11},{9,8},{9,5},{10,8},{4,8}},
                queries[][] = {{12,11},{11,1},{10,12},{9,10},{10,11},{11,12},{2,7},{6,8},{3,2},{9,5},{8,7},{1,4},{3,12},{9,6},{4,3},{11,4},
                        {5,7},{3,9},{3,1},{8,12},{5,12},{0,8},{10,5},{10,11},{12,11},{12,9},{5,4},{11,5},{12,10},{11,0},{6,10},{11,7},
                        {8,10},{2,1},{3,4},
                        {8,7},{11,6},{9,11},{1,4},{10,8},{7,1},{8,7},{9,7},{5,1},{8,10},{11,8},{8,12},{9,12},{12,11},{6,12},{12,11},{6,10},{9,12},{8,10},{8,11},{8,5},{7,9},{12,11},{11,12},{8,0},{12,11},{7,0},{8,7},{5,11},{11,8},{1,9},{4,10},{11,6},{10,12}};
        List<Boolean> ans = checkIfPrerequisite(numCourses, prerequisites, queries);
        for (boolean f : ans)
            System.out.println(f);
    }

    public static List<Boolean> checkIfPrerequisite(
            int numCourses, int[][] prerequisites, int[][] queries) {
        int n = prerequisites.length;
        Map<Integer, Set<Integer>> map = new HashMap<>();
        Map<Integer, Set<Integer>> vmap = new HashMap<>();
        Set<Integer> nset = new HashSet<>();
        for (int i = 0; i < numCourses; i++) {
            nset.add(i);
        }
        for (int i = 0; i < n; i++) {
            int[] pair = prerequisites[i];
            if (!map.containsKey(pair[1]))
//                map.put(pair[1], new ArrayList<>());
            if (!vmap.containsKey(pair[0]))
//                vmap.put(pair[0], new ArrayList<>());
            map.get(pair[1]).add(pair[0]);
            vmap.get(pair[0]).add(pair[1]);
        }
        nset.removeAll(vmap.keySet());
        Map<Integer, Set<Integer>> ansmap = new HashMap<>();
        for (int k : nset) {
            ansmap.put(k, new HashSet<>());
        }
        for (int k : map.keySet()) {
            if (vmap.containsKey(k)) {
                ansmap.put(k, vmap.get(k));
            }
        }
        for (int k : map.keySet()) {
            Set<Integer> vlist = map.get(k);
            Set<Integer> res = new HashSet<>();
            res.addAll(vlist);
            addToMap(vlist, map, res);
            if (res.size() > vlist.size()) {
                res.removeAll(vlist);
                addToMap(res, map, res);
            }
            map.get(k).clear();
            map.get(k).addAll(res);
        }
        List<Boolean> anslist = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            int[] que = queries[i];
            int v = que[0], k = que[1];
            if (map.containsKey(k)) {
                if (map.get(k).contains(v)) anslist.add(true);
                else anslist.add(false);
            } else {
                anslist.add(false);
            }
        }
        return anslist;
    }

    public static void addToMap(Set<Integer> vlist, Map<Integer, Set<Integer>> map, Set<Integer> res) {
        for (int v : vlist) {
            if (map.containsKey(v) && !map.get(v).contains(v))
                res.addAll(map.get(v));
        }
    }


}
