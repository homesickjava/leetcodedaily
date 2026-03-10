package august.daily;

import java.util.ArrayList;
import java.util.HashMap;

public class LintCode127Zuo {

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
        LintCode127Zuo obj = new LintCode127Zuo();
        ArrayList<DirectedGraphNode> ans = obj.topSort(graph);
        for (DirectedGraphNode n : ans) {
            System.out.println(n.label);
        }
    }


    public static ArrayList<DirectedGraphNode> topSort(ArrayList<DirectedGraphNode> graph) {
        HashMap<DirectedGraphNode, Record> order = new HashMap<>();
        for (DirectedGraphNode cur : graph) {
            f(cur, order);
        }
        ArrayList<Record> recordArr = new ArrayList<>();
        for (Record r : order.values()) {
            recordArr.add(r);
        }
        recordArr.sort(new RecordComparator());
        ArrayList<DirectedGraphNode> ans = new ArrayList<DirectedGraphNode>();
        for (Record r : recordArr) {
            ans.add(r.node);
        }
        return ans;
    }

    public static Record f(DirectedGraphNode cur, HashMap<DirectedGraphNode, Record> order) {
        if (order.containsKey(cur)) {
            return order.get(cur);
        }
        int follow = 0;
        for (DirectedGraphNode next : cur.neighbors) {
            follow = Math.max(follow, f(next, order).deep);
        }
        Record ans = new Record(cur, follow + 1);
        order.put(cur, ans);
        return ans;
    }
}
