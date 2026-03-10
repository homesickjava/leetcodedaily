package mode.graph;


import java.util.*;

/**
 * 力扣6255
 * https://leetcode.cn/contest/weekly-contest-322/problems/minimum-score-of-a-path-between-two-cities/
 */
public class Graph {

    public HashMap<Integer, Node> nodes;
    public HashSet<Edge> edges;
    public Node head;
    public int min;
    public Graph() {
        nodes = new HashMap<>();
        edges = new HashSet<>();
        min = Integer.MAX_VALUE;
    }

    public static class Node {
        public int value;
        public int in;
        public int out;
        public ArrayList<Node> nexts;
        public ArrayList<Edge> edges;

        public Node(int v, int in, int out, ArrayList<Node> nexts, ArrayList<Edge> edges) {
            this.value = v;
            this.in = in;
            this.out = out;
            this.nexts = nexts;
            this.edges = edges;
        }
    }

    public static class Edge {
        public Node from;
        public Node to;
        public int weight;
        public Edge(int weight, Node from, Node to) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    public Graph createGraph(int[][] roads, int n) {
        Graph graph = new Graph();
        for (int i = 0; i < roads.length; i++) {
            int weight = roads[i][2];
            int from = roads[i][0];
            int to = roads[i][1];
            if (!graph.nodes.containsKey(from)) {
                graph.nodes.put(from, new Node(from, 0, 0, new ArrayList<>(), new ArrayList<>()));
            }
            if (!graph.nodes.containsKey(to)) {
                graph.nodes.put(to, new Node(to, 0, 0, new ArrayList<>(), new ArrayList<>()));
            }
            Node fromN = graph.nodes.get(from);
            Node toN = graph.nodes.get(to);
            if (from == n) head = fromN;
            if (to == n) head = toN;
            Edge newEdge = new Edge(weight, fromN, toN);
            fromN.nexts.add(toN);
            toN.nexts.add(fromN);
            fromN.out++;
            toN.in++;
            fromN.edges.add(newEdge);
            toN.edges.add(newEdge);
            graph.edges.add(newEdge);
            graph.head = head;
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

    public void bfs(Node start) {
        if (start == null) return;
        Queue<Node> queue = new LinkedList<>();
        HashSet<Node> set = new HashSet<>();
        queue.add(start);
        set.add(start);
        while (!queue.isEmpty()) {
            Node cur = queue.poll();
            for (Node next : cur.nexts) {
                if (!set.contains(next)) {
                    set.add(next);
                    queue.add(next);
                }
            }
            for (Edge edge : cur.edges)
                min = Math.min(min, edge.weight);
        }
    }
}
