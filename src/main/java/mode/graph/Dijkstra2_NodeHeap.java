package mode.graph;

import java.util.HashMap;

public class Dijkstra2_NodeHeap {

    private Graph.Node[] nodes; //堆
    private HashMap<Graph.Node, Integer> heapIndexMap; //反向索引表
    private HashMap<Graph.Node, Integer> distanceMap; //原点到当前点最优距离

    private int size;//堆中有几条记录
    public Dijkstra2_NodeHeap(int size) {
        nodes = new Graph.Node[size];
        heapIndexMap = new HashMap<>();
        distanceMap = new HashMap<>();
        size = size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    //有个点叫做node，现在发现了一个从源节点，出发到达node的距离为distance
    //判断要不要更新，如果需要的话就更新
    public void addOrUpdateOrIgnore(Graph.Node node, int distance) {
        if (inHeap(node)) {
            distanceMap.put(node, Math.min(distanceMap.get(node), heapIndexMap.get(node)));
        }
        if (!isEntered(node)) {
            nodes[size] = node;
            heapIndexMap.put(node, size);
            distanceMap.put(node, distance);
            insertHeapify(node, size++);
        }
    }

    public static HashMap<Graph.Node, Integer> dijkstra2(Graph.Node head, int size) {
        Dijkstra2_NodeHeap nodeHeap = new Dijkstra2_NodeHeap(size);
        nodeHeap.addOrUpdateOrIgnore(head, 0);
        HashMap<Graph.Node, Integer> result = new HashMap<>();
        while (!nodeHeap.isEmpty()) {
            NodeRecord record = nodeHeap.pop();
            Graph.Node cur = record.node;
            int distance = record.distance;
            for (Graph.Edge edge : cur.edges) {
                nodeHeap.addOrUpdateOrIgnore(edge.to, edge.weight + distance);
            }
            result.put(cur, distance);
        }
        return result;
    }

    //node有没有进来过
    private boolean isEntered(Graph.Node node) {
        return heapIndexMap.containsKey(node);
    }

    //node在不在堆上
    private boolean inHeap(Graph.Node node) {
        return isEntered(node) && heapIndexMap.get(node) != -1;
    }

    private void insertHeapify(Graph.Node node, int index) {
        while (distanceMap.get(nodes[index]) < distanceMap.get(nodes[(index - 1)/2])) {
            swap(index, (index - 1) / 2);
            index = (index - 1) / 2;
        }
    }

    private void heapify(int index, int size) {
        int left = index * 2 + 1;
        while (left < size) {
            int smallest = left + 1 < size && distanceMap.get(nodes[left + 1]) < distanceMap.get(nodes[left])
                           ? left + 1
                           : left;
            smallest = distanceMap.get(nodes[smallest]) < distanceMap.get(nodes[index])
                       ? smallest
                       : index;
            if (smallest == index) {
                break;
            }
            swap(smallest, index);
            index = smallest;
            left = index * 2 + 1;
        }
    }

    public NodeRecord pop() {
        NodeRecord nodeRecord = new NodeRecord(nodes[0], distanceMap.get(nodes[0]));
        swap(0, size - 1);
        heapIndexMap.put(nodes[size - 1], -1);
        distanceMap.remove(nodes[size - 1]);
        nodes[size - 1] = null;
        heapify(0, --size);
        return nodeRecord;
    }

    private void swap(int index1, int index2) {
        heapIndexMap.put(nodes[index1], index2);
        heapIndexMap.put(nodes[index2], index1);
        Graph.Node tmp = nodes[index1];
        nodes[index1] = nodes[index2];
        nodes[index2] = tmp;
    }

    public static class NodeRecord {
        public Graph.Node node;
        public int distance;

        public NodeRecord(Graph.Node node, int distance) {
            this.node = node;
            this.distance = distance;
        }
    }
}
