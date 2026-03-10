package dec;

import mode.graph.Graph;
import mode.graph.Graph997;


public class Class997 {

    public static void main(String[] args) {
        int[][]trust = new int[][]{{1,2}};
        System.out.println(findJudge(2, trust));
    }

    public static int findJudge(int n, int[][] trust) {
        if (n == 1 && trust.length == 0) return n;
        Graph997 graph = new Graph997();
        graph.createGraph(trust, n);
        return graph.bfs(graph.head, n);
    }


}
