package july.daily;

import java.util.*;

public class Class2323 {

    public static void main(String[] args) {
        int[] jobs = new int[]{4,2,4,1,1};
        int[] workers = new int[]{3,5,1,5,2};
        System.out.println(minimumTime(jobs, workers));
    }

    public static int minimumTime(int[] jobs, int[] workers) {
        int n = jobs.length;
        Arrays.sort(jobs);
        Arrays.sort(workers);
        Map<Integer, Integer> map = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();
        int idx=0;
        for (int k : jobs) {
            map.put(idx++,k);
        }
        idx=0;
        for (int k : workers)
            map2.put(idx++,k);
        int res = 0;
        for (int i = 0; i < n; i++) {
            int ji = map.get(i);
            int wi = map2.get(i);
            int days = ji/wi;
            if (ji % wi != 0)
                days++;
            res = Math.max(res, days);
        }
        return res;
    }
}
