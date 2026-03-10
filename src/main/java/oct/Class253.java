package oct;

import java.util.*;

public class Class253 {

    public static void main(String[] args) {
        int [][]inte = new int[][]{{0,30},{5,10},{15,20}};//{{9,16},{6,16},{1,9},{3,15}};//{{2,15},{36,45},{9,29},{16,23},{4,9}};//
        System.out.println(minMeetingRooms(inte));
    }

    public static int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        if (intervals == null || n == 0) {
            return 0;
        }
        Arrays.sort(intervals, new MeetingComparator());
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.add(intervals[0][1]);
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (intervals[i][0] >= queue.peek()) {
                queue.poll();
                queue.add(intervals[i][1]);
            } else {
                queue.add(intervals[i][1]);
                ans++;
            }
        }
        return ans;
    }

    static class MeetingComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] o1, int[] o2) {
            return o1[0] - o2[0];
        }
    }
}
