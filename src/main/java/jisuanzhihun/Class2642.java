package jisuanzhihun;

import java.util.*;

class Graph {

    public static void main(String[] args) {
        int[][] edges = new int[][]{{11,6,84715},{7,9,764823},{6,0,315591},{1,4,909432},{6,5,514907},{9,6,105610},{3,10,471042},{7,10,348752},{5,11,715628},{6,1,973999},{8,7,593929},{7,6,64688},{6,4,741734},{10,1,894247},{9,7,81181},{2,11,75418},{12,2,85431},{7,2,260306},{11,9,640614},{2,3,648804},{4,12,568023},{0,8,730096},{9,11,633474},{3,6,390214},{1,10,117955},{9,8,222602},{10,7,689294}};
        Graph g = new Graph(13, edges);
        int[][] edgess = new int[][]{{1,2,36450},{8,0,709628},{2,4,30185},{12,1,21696},{1,8,2553}};
        for (int[] cur : edgess) {
            g.addEdge(cur);
        }
        int[][] shortRoute = new int[][]{{8,9},{1,11},{3,4}};
        for (int cur[] : shortRoute)
            System.out.println(g.shortestPath(cur[0], cur[1]));
        edgess = new int[][]{{4,6,2182},{7,5,206},{5,7,140}};
        for (int[] cur : edgess) {
            g.addEdge(cur);
        }
        System.out.println(g.shortestPath(12,5));
    }


    List<int[]>[] graph = null;
    int n = 0;
    long MAX = Integer.MAX_VALUE;
    public Graph(int n, int[][] edges) {
        this.n = n;
        graph = new List[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] cur : edges) {
            graph[cur[0]].add(new int[]{cur[1], cur[2]});
        }
    }

    public void addEdge(int[] edge) {
        graph[edge[0]].add(new int[]{edge[1], edge[2]});
    }

    public int shortestPath(int node1, int node2) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int dist[] = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[node1] = 0;
        pq.add(new int[]{0, node1});
        while (!pq.isEmpty()) {
            int cur[] = pq.poll();
            int cost = cur[0], node = cur[1];
            if (node == node2) return cost;
            List<int[]> child = graph[node];
            for (int[] c : child) {
                if (dist[c[0]] > c[1] + cost) {
                    dist[c[0]] = c[1] + cost;
                    pq.add(new int[]{dist[c[0]], c[0]});
                }
            }
        }
        return -1;
    }
}
