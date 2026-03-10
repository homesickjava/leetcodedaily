package sep;


import java.util.Arrays;
import java.util.PriorityQueue;

public class Class378 {

    public static void main(String[] args) {
        int [][]matrix = new int[][]{{1,5,9},{10,11,13},{12,13,15}};
        System.out.println(kthSmallest(matrix, 8));
    }

    public static int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for (int[] m : matrix) {
            for (int n : m) {
                queue.add(n);
            }
        }
        while (k-- > 1) {
            queue.poll();
        }
        return queue.poll();
    }

}
