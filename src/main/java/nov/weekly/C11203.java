package nov.weekly;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Stack;

public class C11203 {

    public long minimumFuelCost(int[][] roads, int seats) {
        Graph graph = createGraph(roads);
        dfs(head);
        return 0l;
    }

    Node head = null;

    class Graph {
        public HashMap<Integer, Node> nodes;
        public HashSet<Edge> edges;
        public Graph() {
            nodes = new HashMap<>();
            edges = new HashSet<>();
        }
    }

    class Node {
        public int value;
        public ArrayList<Node> nexts;
        public ArrayList<Edge> edges;
        public Node(int v) {
            this.value = v;
        }
    }

    class Edge {
        public Node from;
        public Node to;
        public Edge(Node from, Node to) {
            this.from = from;
            this.to = to;
        }
    }

    public Graph createGraph(int[][] roads) {
        Graph graph = new Graph();
        for (int i = 0; i < roads.length; i++) {
            int from = roads[i][0];
            int to = roads[i][1];
            if (!graph.nodes.containsKey(from)) {
                if (from == 0) {
                    head = new Node(from);
                }
                graph.nodes.put(from, head);
            }
            if (!graph.nodes.containsKey(to)) {
                if (to == 0) {
                    head = new Node(to);
                }
                graph.nodes.put(to, head);
            }
            Node fromN = graph.nodes.get(from);
            Node toN = graph.nodes.get(to);
            Edge newEdge = new Edge(fromN, toN);
            fromN.nexts.add(toN);
            fromN.edges.add(newEdge);
            graph.edges.add(newEdge);
        }
        return graph;
    }

    public void dfs(Node node) {
        if (node == null) {
            return;
        }
        Stack<Node> stack = new Stack<>();
        HashSet<Node> set = new HashSet<>();
        stack.add(node);
        set.add(node);
        while (!stack.isEmpty()) {
            Node cur = stack.pop();
            for (Node next : cur.nexts) {
                if (!set.contains(next)) {
                    stack.push(cur);
                    set.add(next);
                    System.out.println(next.value);
                    stack.push(next);
                    break;
                }
            }
        }
    }
}
