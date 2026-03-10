package oct;

import java.util.HashMap;
import java.util.Map;

public class Race10073 {

    public static void main(String[] args) {
        int[] flowers = new int[]{1,10,1,10,1,10};
        System.out.println(beautifulBouquet2(flowers, 3));
    }

    static int mod = 1000000007;
    public static int beautifulBouquet2(int[] fs, int cnt) {
        int n = fs.length, ans = 0;
        Map<Integer, Integer> cmap = new HashMap<>();
        for (int l = 0, r = 0; r < n; r++) {
            cmap.put(fs[r], cmap.getOrDefault(fs[r], 0) + 1);
            while (cmap.get(fs[r]) > cnt && l <= r) cmap.put(fs[l], cmap.getOrDefault(fs[l++], 0) - 1);
            ans = (ans + r - l + 1) % mod;
        }
        return ans;
    }

    public static int beautifulBouquet(int[] flowers, int cnt) {
        int ans = flowers.length;
        int len = 2;
        Map<Integer, Integer> m = new HashMap<>();
        int max = 0;
        for (int i = 0; i < flowers.length; i++) {
            if (!m.containsKey(flowers[i])) {
                m.put(flowers[i], 1);
                max = Math.max(max, 1);
            } else {
                m.put(flowers[i], m.get(flowers[i]) + 1);
                max = Math.max(max, m.get(flowers[i]));
            }
        }
        if (max <= cnt) {
            return getSum(flowers.length);
        }
        int L = 0, R = 0;
        for (int i = 0; i < flowers.length; i++) {
            L = i;
            R = L + 1;
            int k = flowers[L];
            while (R < flowers.length) {
                if (flowers[R++] != k) {
                    break;
                }
            }
            if (R - L > cnt) {

            }
        }
        while (len <= flowers.length) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < flowers.length - len + 1; i++) {
                int l = i;
                int r = l + len - 1;
                int j = i;
                while (j >= l && j <= r) {
                    if (!map.containsKey(flowers[j])) {
                        map.put(flowers[j], 1);
                    } else {
                        map.put(flowers[j], map.get(flowers[j]) + 1);
                    }
                    j++;
                }
                boolean f = false;
                for (int v : map.values()) {
                    if (v > cnt) {
                        f = true;
                        break;
                    }
                }
                if (!f) {
                    ans++;
                }
                map.clear();
            }
            len++;
        }
        return ans % (1000000007);
    }

    public static int getSum(int N) {
        if (N % 2 == 0) {
            return (N/2) * (N+1);
        } else {
            return (N/2) * (N+1)  +  (N+1)/2;
        }
    }
}
