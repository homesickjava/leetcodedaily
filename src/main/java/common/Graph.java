package common;

import java.util.*;

public class Graph {

    public HashMap<Integer, Node> nodes;
    public int min;
    public HashSet<Edge> edges;

    public Graph() {
        nodes = new HashMap<>();
        edges = new HashSet<>();
        min = Integer.MAX_VALUE;
    }

    public class Node {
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

    public class Edge {
        public int weight;
        public Node from;
        public Node to;
        public Edge(Node from, Node to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    public Graph createGraph(int[][] roads, int n) {
        Graph graph = new Graph();
        for (int i = 0; i < roads.length; i++) {
            int from = roads[i][0];
            int to = roads[i][1];
            int weight = roads[i][2];
            if (!graph.nodes.containsKey(from)) {
                graph.nodes.put(from, new Node(from, 0, 0, new ArrayList<>(), new ArrayList<>()));
            }
            if (!graph.nodes.containsKey(to)) {
                graph.nodes.put(to, new Node(to, 0, 0, new ArrayList<>(), new ArrayList<>()));
            }
            Node fromN = graph.nodes.get(from);
            Node toN = graph.nodes.get(to);
            Edge newEdge = new Edge(fromN, toN, weight);
            fromN.nexts.add(toN);
            fromN.out++;
            toN.in++;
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

    public int bfs(Node start, int n) {
        if (start == null) return -1;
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
            if (cur.in == n - 1 && cur.out == 0) return cur.value;
        }
        return -1;
    }

    public boolean dfs1697(Node fromN, int to, int weightLimit) {
        if (fromN == null) {
            return false;
        }
        if (fromN.value == to) return true;  //base case : 已经来到了终点
        Stack<Node> stack = new Stack<>();
        HashSet<Node> set = new HashSet<>(); //防止走重复路径
        stack.add(fromN);
        set.add(fromN);
        while (!stack.isEmpty()) {
            Node cur = stack.pop();
            for (Edge edge : cur.edges) {
                if (edge.weight < weightLimit && !set.contains(edge.to)) {
                    if (edge.to.value == to && edge.weight < weightLimit) return true;
                    stack.push(cur); //回溯
                    stack.push(edge.to);
                    set.add(edge.to);
                }
            }
        }
        return false;
    }


    public Graph createGraph6267(List<List<Integer>> edges, int n) {
        Graph graph = new Graph();
        for (int i = 0; i < edges.size(); i++) {
            int from = edges.get(i).get(0);
            int to = edges.get(i).get(1);
            if (!graph.nodes.containsKey(from)) {
                graph.nodes.put(from, new Node(from, 0, 0, new ArrayList<>(), new ArrayList<>()));
            }
            if (!graph.nodes.containsKey(to)) {
                graph.nodes.put(to, new Node(to, 0, 0, new ArrayList<>(), new ArrayList<>()));
            }
            Node fromN = graph.nodes.get(from);
            Node toN = graph.nodes.get(to);
            Edge newEdge = new Edge(fromN, toN, 0);
            fromN.nexts.add(toN);
            fromN.out++;
            toN.in++;
            fromN.edges.add(newEdge);
            graph.edges.add(newEdge);
        }
        return graph;
    }

    public List<Node> list = new ArrayList<>();
    public int bfs6267(Node start, int n) {
        if (start == null) return -1;
        Queue<Node> queue = new LinkedList<>();
        HashSet<Node> set = new HashSet<>();
        queue.add(start);
        set.add(start);
        while (!queue.isEmpty()) {
            Node cur = queue.poll();
            if ((cur.in + cur.out) % 2 != 0) {
                list.add(cur);
            }
            for (Node next : cur.nexts) {
                if (!set.contains(next)) {
                    set.add(next);
                    queue.add(next);
                }
            }
            if (cur.in == n - 1 && cur.out == 0) return cur.value;
        }
        return -1;
    }
}
