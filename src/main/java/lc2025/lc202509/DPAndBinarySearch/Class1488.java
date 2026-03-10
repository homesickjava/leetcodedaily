package lc2025.lc202509.DPAndBinarySearch;

import java.util.*;

public class Class1488 {

    public static void main(String[] args) {
        int []rains = new int[]{1,2,0,2,3,0,1};
        int ans[] = avoidFlood(rains);
        for (int v : ans)
            System.out.println(v);
    }

    public static int[] avoidFlood(int[] rains) {
        int N = rains.length;
        int ans[] = new int[N];
        Arrays.fill(ans, 1);
        Map<Integer, Integer> map = new TreeMap<>();
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < N; i++) {
            if (rains[i] == 0) {
                set.add(i);
            } else {
                ans[i] = -1;
                if (map.containsKey(rains[i])) {
                    Integer ceiling = set.ceiling(map.get(rains[i]));
                    if (ceiling == null) {
                        return new int[]{};
                    }
                    ans[ceiling] = rains[i];
                    set.remove(ceiling);
                }
                map.put(rains[i], i);
            }
        }
        return ans;
    }

}
