package jisuanzhihun;

/*
import com.sun.tools.javac.util.Pair;

import javax.print.DocFlavor;
import java.util.*;

public class W0324 {

    public static void main(String[] args) {
//        System.out.println(maximumLengthSubstring("bcbbbcba"));
//        System.out.println(minOperations(11));
        int[] nums = {6,3,6}, freq = {5,5,4};
        long ans[] = mostFrequentIDs(nums, freq);
        for (long k : ans)
            System.out.println(k);
    }

    public static long[] mostFrequentIDs(int[] nums, int[] freq) {
        int N = nums.length;
        long ans[] = new long[N];
        Map<Long, Integer> map = new TreeMap<>(Collections.reverseOrder());
        for (int i = 0; i < N; i++) {
            long k = freq[i]; int v = nums[i];
            if (map.containsValue(v)) {
                long newk = 0;
                for (Map.Entry<Long, Integer> entry : map.entrySet()) {
                    if (entry.getValue() == v) {
                        newk = entry.getKey();
                        map.remove(entry.getKey());
                        break;
                    }
                }
                if (newk + k > 0)
                    map.put(newk + k, v);
            } else {
                map.put(k, v);
            }
            for (long key : map.keySet()) {
                ans[i] = key;
                break;
            }
        }
        return ans;
    }

    static class MyObj {
        int key;
        int value;

        public MyObj(int k, int v) {
            this.key = k;
            this.value = v;
        }

        public void setKey(int key) {
            this.key = key;
        }

        public int getKey() {
            return key;
        }

        public void setValue(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public boolean equals(MyObj o1, MyObj o2) {
            return o1.key == o2.key && o1.value == o2.value;
        }
    }

    public static int minOperations(int k) {
        int min = k;
        if (k <= 3) return k - 1;
        for (int i = 1; i <= k; i++) {
            int t = 0;
            if (k % i == 0) {
                t = k / i;
            } else {
                t = k / i + 1;
            }
            t = t > 1 ? t + i - 2 : t + i - 1;
            min = Math.min(t, min);
        }
        return min;
    }

    public static int maximumLengthSubstring(String s) {
        int maxCnt = 0, max = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            int l = i, r = l;
            while (l <= r && r < s.length()) {
                char c = s.charAt(r);
                map.put(c, map.getOrDefault(c, 0) + 1);
                maxCnt = Math.max(maxCnt, map.get(c));
                if (maxCnt > 2) {
                    if (map.get(c) > 2)
                        max = Math.max(max, r - l);
                    else
                        max = Math.max(max, r - l + 1);
                    map.clear();
                    maxCnt = 0;
                    break;
                }
                r++;
            }
            if (r == s.length()) {
                max = Math.max(max, r - l);
            }
        }
        return max;
    }


}
*/