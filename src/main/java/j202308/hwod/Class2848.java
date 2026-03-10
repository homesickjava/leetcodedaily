package j202308.hwod;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Class2848 {

    public static void main(String[] args) {
        List<List<Integer>> nums = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        list.add(4); list.add(4);
        nums.add(list);
        List<Integer> list2 = new ArrayList<>();
        list2.add(9); list2.add(10);
        nums.add(list2);
        List<Integer> list3 = new ArrayList<>();
        list3.add(3); list3.add(8);
        nums.add(list3);
        System.out.println(numberOfPoints(nums));
    }

    public static int numberOfPoints(List<List<Integer>> nums) {
        int ans = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < nums.size(); i++) {
            pq.add(new int[]{nums.get(i).get(0), nums.get(i).get(1)});
        }
        int pod[] = pq.poll();
        int start = pod[0], end = pod[1];
        int period = end - start + 1;
        ans += period;
        while (!pq.isEmpty()) {
            pod = pq.poll();
            if (pod[0] <= end) {
                period = pod[1] - end;
                end = pod[1];
                ans += period;
            } else {
                start = pod[0];
                end = pod[1];
                ans += end - start + 1;
            }
        }
        return ans;
    }

}
