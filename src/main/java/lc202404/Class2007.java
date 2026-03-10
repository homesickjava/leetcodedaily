package lc202404;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Class2007 {

    public static void main(String[] args) {
        int[] change = new int[]{1};
        int[] ans = findOriginalArray(change);
        for (int k : ans)
            System.out.println(k);
    }

    public static int[] findOriginalArray(int[] changed) {
        int n = changed.length;
        int []ans = new int[n/2];
        if (n % 2 == 1) return ans;

        Set<Integer> set = new HashSet<>();
        for (int k : changed) set.add(k);
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (changed[i] % 2 == 0) {
                if (set.contains(changed[i] / 2)) {
                    map.put(changed[i], changed[i]/2);
                }
            }
        }
        if (map.size() < n / 2) return ans;
        boolean visited[] = new boolean[n];
        Set<Integer> dup = new HashSet<>();
        for (int i = 0; i < n; i++) {
            if (map.containsKey(changed[i]) && map.values().contains(changed[i])) {
                dup.add(changed[i]);
            }
        }
        int idx = 0;
        for (int i = 0; i < n; i++) {
            if (map.containsKey(changed[i])) {
                if (!(dup.contains(changed[i]) && dup.contains(changed[i] / 2))) {
                    idx++;
                }
            }
        }
        if (idx < n / 2) {
            int []q = new int[n/2];
            return q;
        };
        idx = 0;
        for (int i = 0; i < n; i++) {
            if (map.containsKey(changed[i])) {
                if (!(dup.contains(changed[i]) && dup.contains(changed[i] / 2))) {
                    ans[idx++] = changed[i] / 2;
                }
            }
        }
        return ans;
    }


}
