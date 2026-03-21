package lc202404;

import java.util.ArrayList;
import java.util.List;

public class Class924 {

    public static void main(String[] args) {

        
    }

    static int min = Integer.MAX_VALUE;
    public static int minMalwareSpread(int[][] graph, int[] initial) {
        int n = graph.length, m = initial.length;
        int [][][]dp = new int[n][n][m];
        List<Integer>[] p = new List[n];
        for (int i = 0; i < n; i++) {
            p[i] = new ArrayList();
        }
        List<Integer> ini = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            ini.add(initial[i]);
        }
        boolean visited[] = new boolean[n];
        for (int i = 0; i < m; i++) {
            for (int[] g : graph) {
                p[g[0]].add(g[1]);
                p[g[1]].add(g[0]);
            }
            min = Math.min(min, dfs(p, 0, ini, 1, visited));
        }
        return min;
    }

    //remove kth element in initial
    public static int dfs(List<Integer>[] p, int k, List<Integer> initial, int rest, boolean visited[]) {
        List<Integer> list = p[k];
        for (int m : list) {
            rest++;
            if (!visited[m]) {
                visited[m] = true;
                dfs(p, m, initial, rest, visited);
            }
        }
        return rest;
    }


}
