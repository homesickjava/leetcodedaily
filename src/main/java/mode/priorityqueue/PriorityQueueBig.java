package mode.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueueBig {

    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int i = 0; i < 30; i++) {
            pq.add(i);
        }
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}
