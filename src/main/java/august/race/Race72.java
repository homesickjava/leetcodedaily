package august.race;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Race72 {

    private static int[] parent;

    public static void main(String[] args) {
        int edges[][] = new int[][]{{0,1},{0,2},{0,5},{0,4},{3,2},{6,5}};
        int restricted[] = new int[]{4,2, 1};
        System.out.println(reachableNodes(7, edges, restricted));
    }

    public static int reachableNodes(int n, int[][] edges, int[] restricted) {
        int ans = n;
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < restricted.length; i++) {
            set.add(restricted[i]);
        }
        int m = edges.length;
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < m; i++) {
            parent[edges[i][1]] = edges[i][0];
        }
        for (int k : set)
            parent[k] = k;
        parent[0] = 0;
        for (int i = 0; i < n; i++) {
            int k = find(i);
            if (set.contains(k))
                ans--;
        }
        return ans;
    }

    public static int find(int i) {
        if (i != parent[i]) {
            i = find(parent[i]);
        }
        return i;
    }

}