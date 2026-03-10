package dec.daily;


import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

public class Class1774 {

    public static void main(String[] args) {
        int[] baseCosts = new int[]{10};
        int[] toppingCosts = new int[]{1};
        System.out.println(closestCost(baseCosts, toppingCosts, 1));
    }

    public static int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
        int min = Integer.MAX_VALUE;
        int N = baseCosts.length;
        int M = toppingCosts.length;
        PriorityQueue<Integer> minusQueue = new PriorityQueue<>((a, b) -> Math.abs(a - target) - Math.abs(b - target));
        for (int i = 0; i < N; i++) {
            int rest = target - baseCosts[i];
            minusQueue.add(Math.abs(rest));
            if (rest == 0) return target;
            for (int j = 0; j < M; j++) {
                rest -= toppingCosts[j];
                if (rest == 0) return target;
                minusQueue.add(Math.abs(rest));
                for (int k = 0; k < M; k++) {
                    rest -= toppingCosts[k];
                    if (rest == 0) return target;
                    minusQueue.add(Math.abs(rest));
                }
            }
            min = Math.min(min, minusQueue.poll());
            if (min == 0) return target;
            minusQueue.clear();
        }
        return target - min;
    }

}
