package june.segtree;


import java.util.*;

public class Class406 {

    public static void main(String[] args) {
        Class406 obj = new Class406();
        int people[][] = new int[][]{{7,0},{4,4},{7,1},{5,0},{6,1},{5,2}};
        obj.reconstructQueue(people);
    }

    public int[][] reconstructQueue2(int[][] people) {
        PriorityQueue<Integer> oq = new PriorityQueue<>();
        PriorityQueue<Integer> hq = new PriorityQueue<>();
        for (int i = 0; i < people.length; i++) {
            int h = people[i][0];
            int o = people[i][1];
            oq.add(o);
            hq.add(h);
        }
        while (!oq.isEmpty()) {
            int o = oq.poll();

        }
        return null;
    }

    Map<Integer, List<Integer>> arrordermap = new HashMap<>();
    public int[][] reconstructQueue(int[][] people) {
        List<Integer> list = null;
        for (int i = 0; i < people.length; i++) {
            if (arrordermap.containsKey(people[i][0]))
                list = arrordermap.get(people[i][0]);
             else
                list = new ArrayList<>();
            list.add(people[i][1]);
            arrordermap.put(people[i][0], list);
        }
        Set<Integer> set = new TreeSet<>();
        for (int i = 0; i < people.length; i++) {
            set.add(people[i][0]);
        }
        List<QueueNode> qnlist = new ArrayList<>();
        int order = 0;
        int old = 0;
        for (int s : set) {
            List<Integer> l = arrordermap.get(s);
            for (int i : l) {
                QueueNode qh = new QueueNode();
                qh.height = s;
                if (old == s) {
                    qh.order = order;
                } else {
                    qh.order = ++order;
                }
                qh.arrorder = i;
                qh.score = (qh.order + qh.arrorder) >> 1;
                qnlist.add(qh);
                old = s;
            }
        }
        for (int i = 0; i < qnlist.size(); i++) {
            QueueNode node = qnlist.get(i);
            System.out.println(node.height +" - " + node.score + "- " + node.arrorder);
        }
        return null;
    }

}

class QueueNode implements Comparator<QueueNode>{
    int height;
    int arrorder;
    int score;
    int order;

    @Override
    public int compare(QueueNode o1, QueueNode o2) {
        return o1.score - o2.score;
    }
}