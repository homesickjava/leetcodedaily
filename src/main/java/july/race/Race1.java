package july.race;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class Race1 {

    public static void main(String[] args) {
        int[] arr = new int[]{5,0,0};
        System.out.println(fillCups(arr));
    }

    public static int fillCups(int[] amount) {
        int ans = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b - a);
        for (int i = 0; i < amount.length; i++) {
            pq.add(amount[i]);
        }
        while (!pq.isEmpty()) {
            int i = pq.poll();
            int j = pq.isEmpty()? 0 : pq.poll();
            if (i != 0) {
                --i;
                pq.add(i);
            } else {
                return ans;
            }
            if (j != 0) {
                --j;
                pq.add(j);
            }
            ans++;
        }
        return ans;
    }
}
