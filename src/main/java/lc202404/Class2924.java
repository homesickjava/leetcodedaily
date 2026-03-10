package lc202404;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Class2924 {

    public static void main(String[] args) {
        int edges[][] = new int[][]{};
        System.out.println(findChampion(1, edges));
    }

    public static int findChampion(int n, int[][] edges) {
        List[] p = new List[n];
        for (int i = 0; i < n; i++) {
            p[i] = new ArrayList<>();
        }
        Set<Integer> child = new HashSet<>();
        for (int[] e : edges) {
            p[e[0]].add(e[1]);
            child.add(e[1]);
        }
        List<Integer> parents = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!child.contains(i) && !p[i].isEmpty()) {
                parents.add(i);
            }
        }
        if (parents.isEmpty()) {
            if (n == 1) return 0;
            else return -1;
        } else if (parents.size() == 1) {
            if (child.size() == n - 1)
                return parents.get(0);
            else return -1;
        } else {
            return -1;
        }
    }


}
