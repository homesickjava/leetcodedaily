package mode.graph;



import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Dijkstra {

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
