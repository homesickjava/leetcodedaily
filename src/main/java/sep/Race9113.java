package sep;

import java.util.*;

public class Race9113 {

    public static void main(String[] args) {
        int [][]arr = new int[][]{{441459,446342},{801308,840640},{871890,963447},{228525,336985},{807945,946787},{479815,507766},{693292,944029},{751962,821744}};
        System.out.println(minGroups(arr));
    }

    public static int minGroups(int[][] intervals) {
        List<PriorityQueue<Integer>> list = new ArrayList<>();
        PriorityQueue<Integer> queue = new PriorityQueue<>((a, b) -> b - a);
        list.add(queue);
        Arrays.sort(intervals, new MyComparator());
        PriorityQueue<Integer> minqueue = new PriorityQueue<>();
        for (int a[] : intervals) {
            PriorityQueue<Integer> q = list.get(list.size() - 1);
            int val = minqueue.peek();
            for (PriorityQueue<Integer> pq : list) {
                if (pq.peek() == val) {
                    q = pq;
                }
            }
            if (!q.isEmpty()) {
                if (a[0] > q.peek()) {
                    q.add(a[1]);
                } else {
                    minqueue.add(q.peek());
                    PriorityQueue<Integer> qq = new PriorityQueue<>((c, b) -> b - c);
                    qq.add(a[1]);
                    list.add(q);
                }
            } else {
                list.get(list.size() - 1).add(a[1]);
            }
        }
        return list.size();
    }

    static class MyComparator implements Comparator<int[]> {

        @Override
        public int compare(int[] o1, int[] o2) {
            return o1[0] - o2[0];
        }
    }
}

