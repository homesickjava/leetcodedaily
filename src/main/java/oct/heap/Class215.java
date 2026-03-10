package oct.heap;

import java.util.PriorityQueue;

public class Class215 {

    public static void main(String[] args) {
        int nums[] = new int[]{3,2,3,1,2,4,5,5,6};
        System.out.println(findKthLargest(nums, 4));
    }

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>((a, b) -> b - a);
        for (int m : nums)
            queue.add(m);
        while (k-- > 1) {
            queue.poll();
        }
        return queue.poll();
    }

}
