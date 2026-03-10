package mode.graph;

import java.util.*;

public class Class882 {



    public int reachableNodes(int[][] edges, int maxMoves, int n) {
        Map<Integer, Map<Integer, Integer>> graph = new HashMap<>();
        for (int edge[] : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            graph.computeIfAbsent(u, x -> new HashMap<>()).put(v, w);
            graph.computeIfAbsent(v, x -> new HashMap<>()).put(u, w);
        }

        PriorityQueue<ANode> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.dist, b.dist)
        );
        pq.offer(new ANode(0, 0));

        Map<Integer, Integer> dist = new HashMap<>();
        dist.put(0, 0);
        Map<Integer, Integer> used = new HashMap<>();
        int ans = 0;

        while (!pq.isEmpty()) {
            ANode aNode = pq.poll();
            int node = aNode.node;
            int d = aNode.dist;

            if (d > dist.getOrDefault(node, 0)) continue;
            ans++;

            if (!graph.containsKey(node)) continue;
            for (int nei : graph.get(node).keySet()) {
                int weight = graph.get(node).get(nei);
                int v = Math.min(weight, maxMoves - d);
                used.put(n * node + nei, v);

                int d2 = d + weight + 1;
                if (d2 < dist.getOrDefault(nei, maxMoves + 1)) {
                    pq.offer(new ANode(nei, d2));
                    dist.put(nei, d2);
                }
            }
        }

        for (int [] edge : edges) {
            ans += Math.min(edge[2],
                    used.getOrDefault(edge[0] * n + edge[1], 0) +
                    used.getOrDefault(edge[1] * n + edge[0], 0));
        }

        return ans;
    }

    class ANode {
        int node;
        int dist;
        public ANode(int node, int dist) {
            this.node = node;
            this.dist = dist;
        }
    }

    public HashMap<Integer, Graph.Node> nodes;
    public HashSet<Graph.Edge> edgeSet;
    public Class882() {
        nodes = new HashMap<>();
        edgeSet = new HashSet<>();
    }

    /*
    public int reachableNodes2(int[][] edges, int maxMoves, int n) {
        if (edges == null || edges.length == 0) {
            return 0;
        }
        int ans = 0;
        Graph graph = new Graph();
        for (int[] edge : edges) {
            int in = edge[0];
            int out = edge[1];
            int newnodes = edge[2];
            Graph.Node nodeIn = new Graph.Node(in);
            int count = 10000;
            nodes.put(in, nodeIn);
            for (int i = 0; i < newnodes; i++) {
                Graph.Node cur = new Graph.Node(count + i);
                nodeIn.nexts = new ArrayList<>();
                nodeIn.nexts.add(cur);
                nodeIn.edges = new ArrayList<>();
                Graph.Edge edg = new Graph.Edge(1, nodeIn, cur);
                nodeIn.edges.add(edg);
                nodes.put(count + i, cur);
                edgeSet.add(edg);
                nodeIn = cur;
            }
            Graph.Node nodeOut = new Graph.Node(out);
            nodeIn.nexts = new ArrayList<>();
            nodeIn.nexts.add(nodeOut);
            nodeIn.edges = new ArrayList<>();
            Graph.Edge edgeOut = new Graph.Edge(1, nodeIn, nodeOut);
            nodeIn.edges.add(edgeOut);
            nodes.put(out, nodeOut);
            edgeSet.add(edgeOut);

            graph.nodes = nodes;
            graph.edges = edgeSet;
        }
        return ans;
    }
    */


    public static HashMap<Graph.Node, Integer> dijkstra(Graph.Node from) {
        HashMap<Graph.Node, Integer> distanceMap = new HashMap<>();
        distanceMap.put(from, 0);
        HashSet<Graph.Node> selectedNodes = new HashSet<>();//打过对号的点
        Graph.Node minNode = getMinDistanceAndUnselectedNode(distanceMap, selectedNodes);
        while (minNode != null) {
            int distance = distanceMap.get(minNode);
            for (Graph.Edge edge : minNode.edges) {
                Graph.Node toNode = edge.to;
                if (!distanceMap.containsKey(toNode)) {
                    distanceMap.put(toNode, distance + edge.weight);
                } else {
                    distanceMap.put(edge.to, Math.min(distanceMap.get(toNode), distance + edge.weight));
                }
            }
            selectedNodes.add(minNode);
            minNode = getMinDistanceAndUnselectedNode(distanceMap, selectedNodes);
        }
        return distanceMap;
    }

    public static Graph.Node getMinDistanceAndUnselectedNode(
            HashMap<Graph.Node, Integer> distanceMap, HashSet<Graph.Node> selectedNodes) {
        Graph.Node minNode = null;
        int minDistance = Integer.MAX_VALUE;
        for (Map.Entry<Graph.Node, Integer> entry : distanceMap.entrySet()) {
            Graph.Node node = entry.getKey();
            int distance = entry.getValue();
            if (!selectedNodes.contains(node) && distance < minDistance) {
                minNode = node;
                minDistance = distance;
            }
        }
        return minNode;
    }

}
