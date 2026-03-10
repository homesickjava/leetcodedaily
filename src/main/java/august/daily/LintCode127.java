package august.daily;

import java.util.*;

public class LintCode127 {

    public static void main(String[] args) {
        ArrayList<DirectedGraphNode> graph = new ArrayList<>();
        DirectedGraphNode n0 = new DirectedGraphNode(0);
        DirectedGraphNode n1 = new DirectedGraphNode(1);
        DirectedGraphNode n2 = new DirectedGraphNode(2);
        DirectedGraphNode n3 = new DirectedGraphNode(3);
        DirectedGraphNode n4 = new DirectedGraphNode(4);
        DirectedGraphNode n5 = new DirectedGraphNode(5);
        n0.neighbors.add(n1);
        n0.neighbors.add(n2);
        n0.neighbors.add(n3);
        n1.neighbors.add(n4);
        n2.neighbors.add(n4);
        n2.neighbors.add(n5);
        n3.neighbors.add(n4);
        n3.neighbors.add(n5);
        graph.add(n0);
        LintCode127 obj = new LintCode127();
        ArrayList<DirectedGraphNode> ans = obj.topSort(graph);
        for (DirectedGraphNode n : ans) {
            System.out.println(n.label);
        }
    }

    public ArrayList<DirectedGraphNode> topSort(ArrayList<DirectedGraphNode> graph) {
        Map<DirectedGraphNode, Record> map = new HashMap<>();
        for (DirectedGraphNode node : graph) {
            process(node, map);
        }
        ArrayList<Record> list = new ArrayList<>();
        for (Record re : map.values()) {
            list.add(re);
        }
        list.sort(new RecordComparator());
        ArrayList<DirectedGraphNode> ans = new ArrayList<>();
        for (Record r : list ) {
            ans.add(r.node);
        }
        return ans;
    }

    public Record process(DirectedGraphNode node, Map<DirectedGraphNode, Record> record) {
        if (record.containsKey(node)) {
            return record.get(node);
        }
        int deep = 0;
        for (DirectedGraphNode cur : node.neighbors) {
            deep = Math.max(deep, process(cur, record).deep);
        }
        Record re = new Record(node, deep + 1);
        record.put(node, re);
        return re;
    }

}

class Record {
    DirectedGraphNode node;
    int deep;
    public Record(DirectedGraphNode node, int deep) {
        this.node = node;
        this.deep = deep;
    }
}

class RecordComparator implements Comparator<Record> {

    @Override
    public int compare(Record o1, Record o2) {
        return o2.deep - o1.deep;
    }
}

class DirectedGraphNode {
    int label;
    List<DirectedGraphNode> neighbors;
    DirectedGraphNode(int x) {
        label = x;
        neighbors = new ArrayList<DirectedGraphNode>();
    }
}