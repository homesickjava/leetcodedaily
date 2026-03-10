package j202310.hwod;

import java.util.PriorityQueue;

public class Books {

    public static void main(String[] args) {
        int[][] books = new int[][]{{20,16}, {15,11}, {10,10}, {9,10}};
        System.out.println(putBook(books));
    }

    public static int putBook(int[][] books) {
        if (books.length == 0) return 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] == b[1] ? a[0] - b[0] : a[1] - b[1]);
        for (int i = 0; i < books.length; i++) {
            pq.add(books[i]);
        }
        int[] cur = pq.poll();
        int ans = 1;
        while (!pq.isEmpty()) {
            int []next = pq.poll();
            if (cur[0] < next[0] && cur[1] < next[1]) {
                ans++;
                cur = next;
            }
        }
        return ans;
    }
}
