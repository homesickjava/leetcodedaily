package june.segtree;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Class6103 {

    Map<Integer, Node2055> map = new HashMap<Integer, Node2055>();
    Map<Integer,Integer> map2 = new HashMap<Integer, Integer>();

    public int minimumScore(int[] nums, int[][] edges) {
        for (int i = 0; i < nums.length; i++) {
            Node2055 node = new Node2055(i);
            node.weight = nums[i];
            map.put(i, node);
            map2.put(i,nums[i]);
        }
        for (int i = 0; i < edges.length; i++) {
            for (int j = 0; j < edges[i].length; j++) {
                map.get(edges[i][0]).nexts.add(map.get(edges[i][1]));
                map.get(edges[i][1]).nexts.add(map.get(edges[i][0]));
            }
        }

        for (int i = 0; i < map.size(); i++) {

        }
        return 0;
    }
}


class Node2055 {
    int val;
    int weight;
    List<Node2055> nexts;

    public Node2055(int val) {
        this.val = val;
    }
}