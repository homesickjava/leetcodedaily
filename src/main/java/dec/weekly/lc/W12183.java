package dec.weekly.lc;

import common.Graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class W12183 {

    public static void main(String[] args) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> edge1 = new ArrayList<>(); edge1.add(1); edge1.add(2);
        List<Integer> edge2 = new ArrayList<>(); edge2.add(2); edge2.add(3);
        List<Integer> edge3 = new ArrayList<>(); edge3.add(3); edge3.add(4);
        List<Integer> edge4 = new ArrayList<>(); edge4.add(4); edge4.add(2);
        List<Integer> edge5 = new ArrayList<>(); edge5.add(1); edge5.add(4);
        List<Integer> edge6 = new ArrayList<>(); edge6.add(2); edge6.add(5);
        list.add(edge1); list.add(edge2); list.add(edge3);
        list.add(edge4); list.add(edge5); list.add(edge6);
        System.out.println(isPossible(5, list));
    }

    public static boolean isPossible(int n, List<List<Integer>> edges) {
        boolean f = false;
        Graph graph = new Graph();
        graph.createGraph6267(edges, n);
        graph.bfs6267(graph.nodes.get(1), n);
        List<Graph.Node> list = graph.list;
        if (list.size() > 4) return false;
        Set<Graph.Node> res = new HashSet<>();
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                ArrayList<Graph.Edge> edgeList = list.get(i).edges;
                for (Graph.Edge edge : edgeList) {
                    if (edge.to.value == list.get(j).value && !res.contains(edge.to) && !res.contains(list.get(j))) {
                        res.add(list.get(i));
                        res.add(list.get(j));
                    }
                }
            }
        }
        return res.size() == list.size();
    }


}
