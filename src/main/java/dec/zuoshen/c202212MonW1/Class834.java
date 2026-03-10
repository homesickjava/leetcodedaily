package dec.zuoshen.c202212MonW1;

import java.util.ArrayList;

public class Class834 {

    public static void main(String[] args) {
        Class834 obj = new Class834();
        int[][] edges = new int[][]{{0,1},{0,2},{2,3},{2,4},{2,5}};
        int ans[] = obj.sumOfDistancesInTree(6, edges);
        for (int k : ans)
            System.out.println(k);
    }

    public int N = 30001;
    public int []size = new int[N];
    public int []distance = new int[N];

    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        collect(0, -1, graph);
        int[] ans = new int[n];
        setAns(0, -1, 0, graph, ans);
        return ans;
    }

    public void collect(int cur, int father, ArrayList<ArrayList<Integer>> graph) {
        size[cur] = 1;
        distance[cur] = 0;
        for (int next : graph.get(cur)) {
            if (next != father) { //下级节点不能是父
                collect(next, cur, graph);
                distance[cur] += distance[next] + size[next];
                size[cur] += size[next];
            }
        }
    }

    public void setAns(int cur, int father, int upDistance,
                       ArrayList<ArrayList<Integer>> graph, int ans[]) {
        ans[cur] = distance[cur] + upDistance;
        for (int next : graph.get(cur)) {
            if (next != father) {
                setAns(next, cur,
                        ans[cur] + size[0] - distance[next] - (size[next] << 1),
                        graph, ans);
            }
        }
    }

}
