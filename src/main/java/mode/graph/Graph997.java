package mode.graph;

import java.util.*;

public class Graph997 {

    public HashMap<Integer, Node> nodes;
    public int min;
    public Node head;
    public Graph997() {
        nodes = new HashMap<>();
        min = Integer.MAX_VALUE;
    }

    public static class Node {
        public int value;
        public int in;
        public int out;
        public ArrayList<Node> nexts;

        public Node(int v, int in, int out, ArrayList<Node> nexts) {
            this.value = v;
            this.in = in;
            this.out = out;
            this.nexts = nexts;
        }
    }

    public Graph997 createGraph(int[][] roads, int n) {
        Graph997 graph = new Graph997();
        for (int i = 0; i < roads.length; i++) {
            int from = roads[i][0];
            int to = roads[i][1];
            if (!graph.nodes.containsKey(from)) {
                graph.nodes.put(from, new Node(from, 0, 0, new ArrayList<>()));
            }
            if (!graph.nodes.containsKey(to)) {
                graph.nodes.put(to, new Node(to, 0, 0, new ArrayList<>()));
            }
            Node fromN = graph.nodes.get(from);
            Node toN = graph.nodes.get(to);
            head = head == null ? fromN : head;
            fromN.nexts.add(toN);
            fromN.out++;
            toN.in++;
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



}