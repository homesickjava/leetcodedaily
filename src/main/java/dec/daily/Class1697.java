package dec.daily;


import common.Graph;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;


public class Class1697 {

    public static void main(String[] args) {
        int[][] edgeList = new int[][]{{9,14,88},{11,27,51},{29,22,58},{29,27,26},{18,20,97},{25,4,12},{2,4,16},{17,18,40},{21,9,37},{3,14,6},{8,23,24},{7,27,39},{24,16,95},{9,29,19},{9,18,22},{26,21,12},{12,14,81},{6,14,79},{3,16,47},{13,19,18},{24,15,59},{14,20,26},{24,20,14},{25,26,7},{13,12,81},{1,0,51},{17,4,39},{8,16,77},{28,9,53},{23,6,40},{29,18,31},{10,9,35},{29,27,7},{1,29,91},{10,19,70},{28,29,58},{20,17,86},{21,14,77},{19,4,43},{26,21,22},{2,26,61},{24,22,16}};
        int[][] queries = new int[][]{{21,10,1},{14,2,21},{15,11,64},{21,27,17},{3,26,1},{26,18,93},{8,6,5},{18,19,62},{19,18,30},{7,25,76},{0,20,78},{11,6,16},{16,2,91},{22,21,66},{28,24,95},{19,4,18},{14,23,37},{19,27,7},{15,10,83},{23,5,59},{17,12,9},{26,5,90},{26,24,46},{21,29,30},{24,18,54},{27,3,94},{1,23,75},{28,22,75},{27,11,32},{11,20,62},{12,11,10},{17,14,4},{27,22,67},{19,0,25},{16,24,38},{23,6,35},{11,21,96},{28,14,38},{29,17,8},{10,21,85},{2,27,97},{25,13,98}};
        Class1697 obj = new Class1697();
        boolean[] ans = obj.distanceLimitedPathsExist(30, edgeList, queries);
        for (boolean f : ans)
            System.out.println(f);
    }

    public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
        Arrays.sort(edgeList, (a, b) -> a[2] - b[2]);
        Integer[] index = new Integer[queries.length];
        for (int i = 0; i < queries.length; ++i) {
            index[i] = i;
        }
        Arrays.sort(index, (a, b) -> queries[a][2] - queries[b][2]);
        int[] uf = new int[n];
        for (int i = 0; i < n; ++i) {
            uf[i] = i;
        }
        boolean[] ans = new boolean[queries.length];
        int k = 0;
        for (int i : index) {
            while (k < edgeList.length && edgeList[k][2] < queries[i][2]) {
                merge(uf, edgeList[k][0], edgeList[k][1]);
                k++;
            }
            ans[i] = find(uf, queries[i][0]) == find(uf, queries[i][1]);
        }
        return ans;
    }
    public int find(int[] uf, int x) {
        if (uf[x] == x) {
            return x;
        }
        return uf[x] = find(uf, uf[x]);
    }
    public void merge(int[] uf, int x, int y) {
        x = find(uf, x);
        y = find(uf, y);
        uf[y] = x;
    }


    public boolean[] distanceLimitedPathsExist3(int n, int[][] edgeList, int[][] queries) {
        Integer []idx = new Integer[queries.length];
        for (int i = 0; i < queries.length; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a, b) -> queries[a][2] - queries[b][2]);
        Arrays.sort(edgeList, (a, b) -> a[2] - b[2]);
        boolean []ans = new boolean[queries.length];
        UnionFind1697 uf = new UnionFind1697(n);
        int j = 0;
        for (int i = 0; i < idx.length; i++) {
            while ( j < edgeList.length ) {
                if (edgeList[j][2] < queries[idx[i]][2]) {
                    uf.union(edgeList[j]);
                    ++j;
                } else {
                    break;
                }
            }
            ans[idx[i]] = uf.parent[queries[idx[i]][0]] == uf.parent[queries[idx[i]][1]];
        }
        return ans;
    }

    class UnionFind1697 {
        int []node = null;
        int []parent = null;
        int []help = null;
        int []size = null;

        public UnionFind1697(int n) {
            node = new int[n];
            parent = new int[n];
            help = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                node[i] = i;
                parent[i] = i;
                size[i] = 1;
            }
        }


        private int find(int i) {
            int hi = 0;
            while (i != parent[i]) {
                help[hi++] = i;
                i = parent[i];
            }
            for (hi--; hi >= 0; hi--) {
                parent[help[hi]] = i;
            }
            return i;
        }

        public void union(int cur[]) {
            int f1 = find(cur[0]);
            int f2 = find(cur[1]);
            if (f1 != f2) {
                if (size[f1] >= size[f2]) {
                    size[f1] += size[f2];
                    parent[f2] = f1;
                } else {
                    size[f2] += size[f1];
                    parent[f1] = f2;
                }
            }
        }
    }

    //因为是无向边，所以这个方法不对~~~
    public static boolean[] distanceLimitedPathsExist2(int n, int[][] edgeList, int[][] queries) {
        Graph graph = new Graph();
        graph = graph.createGraph(edgeList, n);
        boolean []ans = new boolean[queries.length];
        for (int i = 0; i < queries.length; i++) {
            if (graph.nodes.get(queries[i][1]).in > 0) {
                ans[i] = graph.dfs1697(graph.nodes.get(queries[i][0]), queries[i][1], queries[i][2]);
            }
        }
        return ans;
    }

}
