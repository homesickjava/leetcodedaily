package mode.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueueSmall {

    public static void main(String[] args) {
        PriorityQueue<Integer> pqueue = new PriorityQueue<>();
        for (int i = 0; i < 30; i++) {
            pqueue.add(i);
        }
        while (!pqueue.isEmpty()) {
            System.out.println(pqueue.poll());
        }
    }
}
