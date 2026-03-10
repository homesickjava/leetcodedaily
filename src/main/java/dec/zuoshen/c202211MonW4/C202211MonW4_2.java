package dec.zuoshen.c202211MonW4;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;

/**
 * 力扣1049题
 * https://leetcode.cn/problems/last-stone-weight-ii/
 */
public class C202211MonW4_2 {

    public int lastStoneWeightII(int[] stones) {
        Arrays.sort(stones);
        Deque<Integer> queue = new LinkedList<>();
        PriorityQueue<Integer> pqueue = new PriorityQueue<>();
        for (int k : stones) queue.add(k);
        while (!queue.isEmpty()) {
            int A = 0, B = 0, C = 0, D = 0;
            A = queue.removeFirst();
            B = queue.removeFirst();
            C = queue.removeLast();
            D = queue.removeLast();
            if (Math.abs(A - B) <= Math.abs(C - D)) {
                pqueue.add(A - B);
                queue.addLast(D);
                queue.addLast(C);
            }
        }
        return 0;
    }

}
