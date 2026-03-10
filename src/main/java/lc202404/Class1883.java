package lc202404;

import java.math.BigDecimal;

public class Class1883 {

    public static void main(String[] args) {
        int[] dist = { 1,3,2};
        int speed = 4, hoursBefore = 2;
        System.out.println(minSkips(dist, speed, hoursBefore));
    }

    public static int minSkips(int[] dist, int speed, int hoursBefore) {
        int sum = 0;
        for (int k : dist) sum += k;
        if (sum/speed > hoursBefore) return -1;
        int n = dist.length;
        return process(dist, 0, speed, hoursBefore, 0, 0);
    }

    static int cnt = 0;

    public static int process(int[] dist, int i, int speed, int hoursBefore, int cnt, double time) {
        if (time > hoursBefore) return Integer.MAX_VALUE;
        if (i == dist.length - 1) return cnt;
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
        if (dist[i] % speed == 0) {
            return process(dist, i + 1, speed, hoursBefore, cnt, time + dist[i]/speed);
        } else {
            double r = new BigDecimal(dist[i]).divide(new BigDecimal(speed)).setScale(2).doubleValue();
            min1 = process(dist, i + 1, speed, hoursBefore, cnt + 1, time + r);
            min2 = process(dist, i + 1, speed, hoursBefore, cnt, time + dist[i]/speed + 1);
            return Math.min(min1, min2);
        }
    }


}
