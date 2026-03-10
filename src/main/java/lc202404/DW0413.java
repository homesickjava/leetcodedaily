package lc202404;

import mode.graph.Graph;

import java.util.*;

public class DW0413 {

    public static void main(String[] args) {
//        System.out.println(scoreOfString("zaz"));
//        int [][]points = new int[][]{{2,3},{1,2}};
//        int w = 0;
//        System.out.println(minRectanglesToCoverPoints(points, w));
        int n = 8, edges[][] = {{4,0,5},{3,7,3},{0,2,3},{3,5,3},{7,0,1},{2,0,3},{7,7,10}}, disappear[] = {15,8,4,3,9,18,9,13};
        int ans[] = minimumTime(n , edges, disappear);
        for (int k :ans) System.out.println(k);
    }


    public static int[] minimumTime(int n, int[][] edges, int[] disappear) {
        Graph graph = new Graph(n);
        graph = graph.createGraph(edges, n);
        int ans [] = new int[n];
        Arrays.fill(ans, -1);
        ans[0] = 0;
        boolean visited[] = new boolean[n];
        HashMap<Graph.Node, Integer> distanceMap = graph.dijkstra(graph.nodes.get(0), disappear, ans, visited);
        return ans;
    }

    static class Graph {

        public HashMap<Integer, Graph.Node> nodes;
        public int min;
        public HashSet<Graph.Edge> edges;
        public int n = 0;

        public Graph(int n) {
            nodes = new HashMap<>();
            edges = new HashSet<>();
            min = Integer.MAX_VALUE;
            this.n = n;
        }

        public class Node {
            public int value;
            public int in;
            public int out;
            public ArrayList<Graph.Node> nexts;
            public ArrayList<Graph.Edge> edges;

            public Node(int v, int in, int out, ArrayList<Graph.Node> nexts, ArrayList<Graph.Edge> edges) {
                this.value = v;
                this.in = in;
                this.out = out;
                this.nexts = nexts;
                this.edges = edges;
            }
        }

        public class Edge {
            public int weight;
            public Graph.Node from;
            public Graph.Node to;

            public Edge(Graph.Node from, Graph.Node to, int weight) {
                this.from = from;
                this.to = to;
                this.weight = weight;
            }
        }

        public Graph createGraph(int[][] roads, int n) {
            Graph graph = new Graph(n);
            for (int i = 0; i < roads.length; i++) {
                int from = roads[i][0];
                int to = roads[i][1];
                if (from == to) continue;
                int weight = roads[i][2];
                if (!graph.nodes.containsKey(from)) {
                    graph.nodes.put(from, new Graph.Node(from, 0, 0, new ArrayList<>(), new ArrayList<>()));
                }
                if (!graph.nodes.containsKey(to)) {
                    graph.nodes.put(to, new Graph.Node(to, 0, 0, new ArrayList<>(), new ArrayList<>()));
                }
                Graph.Node fromN = graph.nodes.get(from);
                Graph.Node toN = graph.nodes.get(to);
                Graph.Edge newEdge = new Graph.Edge(fromN, toN, weight);
                fromN.nexts.add(toN);
                toN.nexts.add(fromN);
                fromN.out++;
                toN.in++;
                fromN.edges.add(newEdge);
                graph.edges.add(newEdge);
                newEdge = new Edge(toN, fromN, weight);
                toN.edges.add(newEdge);
                graph.edges.add(newEdge);
            }
            return graph;
        }

        public HashMap<Node, Integer> dijkstra(Node from, int[] disappear, int[] ans, boolean[] visited) {
            HashMap<Node, Integer> distanceMap = new HashMap<>();
            distanceMap.put(from, 0);
            if (from == null) {
                return distanceMap;
            }
            HashSet<Node> selectedNodes = new HashSet<>();//打过对号的点
            Node minNode = getMinDistanceAndUnselectedNode(distanceMap, selectedNodes, ans);
            while (minNode != null) {
                int distance = distanceMap.get(minNode);
                for (Edge edge : minNode.edges) {
                    Node toNode = edge.to;
                    if (!visited[toNode.value]) {
                        if (!distanceMap.containsKey(toNode)) {
                            distanceMap.put(toNode, distance + edge.weight);
                            if (disappear[toNode.value] <= distance + edge.weight) ans[toNode.value] = -1;
                            else ans[toNode.value] = distance + edge.weight;
                        } else {
                            distanceMap.put(edge.to, Math.min(distanceMap.get(toNode), distance + edge.weight));
                            if (disappear[toNode.value] <= Math.min(distanceMap.get(toNode), distance + edge.weight))
                                ans[toNode.value] = -1;
                            else ans[toNode.value] = Math.min(distanceMap.get(toNode), distance + edge.weight);
                        }
                        visited[toNode.value] = true;
                    }
                }
                selectedNodes.add(minNode);
                minNode = getMinDistanceAndUnselectedNode(distanceMap, selectedNodes, ans);
            }
            return distanceMap;
        }

        public Node getMinDistanceAndUnselectedNode(
                HashMap<Node, Integer> distanceMap, HashSet<Node> selectedNodes, int[] ans) {
            Node minNode = null;
            int minDistance = Integer.MAX_VALUE;
            for (Map.Entry<Node, Integer> entry : distanceMap.entrySet()) {
                Node node = entry.getKey();
                int distance = entry.getValue();
                if (!selectedNodes.contains(node) && distance < minDistance && node != null && ans[node.value] != -1) {
                    minNode = node;
                    minDistance = distance;
                }
            }
            return minNode;
        }
    }




        public static int minRectanglesToCoverPoints(int[][] points, int w) {
        int n = points.length;
        Arrays.sort(points, (a, b) -> a[0] - b[0]);

        int ans = 1, left = points[0][0], right = left + w;
        for (int i = 1; i < n; i++) {
            if (points[i][0] <= right) {
                continue;
            } else {
                ans++;
                left = points[i][0];
                right = left + w;
            }
        }
        return ans;
    }

    public static int scoreOfString(String s) {
        int ans = 0;
        for (int i = 1; i < s.length(); i++) {
            ans += Math.abs((int) s.charAt(i) - (int) s.charAt(i - 1));
        }
        return ans;
    }








}


