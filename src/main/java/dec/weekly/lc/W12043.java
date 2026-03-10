package dec.weekly.lc;


import mode.graph.Graph;

import java.util.*;

public class W12043 {

    public static void main(String[] args) {
        W12043 obj = new W12043();
        int[][] roads = new int[][]{{13,1,7712},{10,26,8243},{27,13,214},{16,10,5757},{26,2,1461},{6,19,5731},{22,17,7599},{14,21,2123},{26,28,8857},{19,17,5478},{19,25,534},{12,26,5019},{10,19,6315},{26,24,6965},{8,19,7719},{1,15,5928},{13,16,7338},{5,13,1800},{9,23,6607},{13,19,5763},{15,11,19},{24,2,542},{12,24,4507},{19,28,3891},{1,19,1074},{20,12,6900},{8,6,7278},{16,26,7075},{27,22,1056},{19,12,554},{4,18,5824},{25,28,352},{6,25,8807},{7,5,9808},{11,7,8298},{17,8,6415},{5,26,5034},{5,16,6159},{2,27,8001},{16,19,720},{19,22,2295},{10,20,5053}};
        System.out.println(obj.minScore(28, roads));
    }

    public int minScore(int n, int[][] roads) {
        Graph graph = new Graph();
        graph = graph.createGraph(roads, n);
        Graph.Node head = graph.head;
        graph.bfs(head);
        return graph.min;
    }

    /**
     * 这题不适合用并查集
     */
    public class UnionFind {

        private int[] parent;
        private int[] size;
        private int[] help;
        private int[] mindist;
        private Set<Integer>[] cities;

        public UnionFind(int n, int[][] roads) {
            parent = new int[n + 1];
            size = new int[n + 1];
            help = new int[n + 1];
            mindist = new int[n + 1];
            cities = new HashSet[n + 1];
            Arrays.fill(mindist, 10000);
            for (int i = 1; i <= n; i++) {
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

        public void union(int[] r1) {
            int i1 = r1[0];
            int i2 = r1[1];
            int f1 = find(i1);
            int f2 = find(i2);
            if (f1 != f2) {
                if (size[f1] >= size[f2]) {
                    size[f1] += size[f2];
                    parent[f2] = f1;
                    cities[f1] = cities[f1] == null ? new HashSet<>() : cities[f1];
                    cities[f1].add(i1);cities[f1].add(i2);
                } else {
                    size[f2] += size[f1];
                    parent[f1] = f2;
                    cities[f2] = cities[f2] == null ? new HashSet<>() : cities[f2];
                    cities[f2].add(i1);cities[f2].add(i2);
                }
            }
            int min = Math.min(Math.min(mindist[f1], mindist[f2]), r1[2]);
            mindist[f1] = min;
            mindist[f2] = min;
        }
    }


}
