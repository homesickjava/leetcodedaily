package lc2026.lc202603.similar3129dp;

import java.util.*;

public class Class3600 {

    public static void main(String[] args) {

    }

    public static int maxStability(int n, int[][] edges, int k) {
        int N = edges.length;
        boolean[] visited = new boolean[N];
        PriorityQueue<int[]> pq1 = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        PriorityQueue<int[]> pq0 = new PriorityQueue<>((a, b) -> b[2] - a[2]);
        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();
        int ans = 0, min = Integer.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            int [] edge = edges[i];
            if (visited[edge[0]] && visited[edge[1]]) return -1;
            set.add(edge[0]);
            set.add(edge[1]);
            if(edge[3] == 1) {
                visited[edge[0]] = true;
                visited[edge[1]] = true;
                pq1.add(edge);
                map.putIfAbsent(edge[0], new ArrayList<>());
                map.get(edge[0]).add(edge[1]);
                map.putIfAbsent(edge[1], new ArrayList<>());
                map.get(edge[1]).add(edge[0]);
                min = Math.min(min, edge[2]);
            } else  {
                pq0.add(edge);
            }
        }
        if (set.size() < n) return -1;
        while (!pq0.isEmpty()) {
            int [] edge =  pq0.poll();
        }

        return 0;
    }

}
