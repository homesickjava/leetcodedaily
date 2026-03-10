package nov;

import java.util.PriorityQueue;

public class CoffeeDP {

    public static int minTime(int[] arr, int n, int a, int b) {
        PriorityQueue<CoffeeTime> queue = new PriorityQueue<>();
        for (int i = 0; i < arr.length; i++) {
            CoffeeTime obj = new CoffeeTime(0, arr[i]);
            queue.add(obj);
        }

        int drinks[] = new int[n];
        for (int i = 0; i < n; i++) {
            CoffeeTime ct = queue.poll();
            ct.startTime += ct.waitTime;
            drinks[i] = ct.startTime;
            queue.add(ct);
        }
        return 0;
    }

    static class CoffeeTime {
        int startTime;
        int waitTime;

        public CoffeeTime(int st, int wt) {
            this.startTime = st;
            this.waitTime = wt;
        }
    }

}
