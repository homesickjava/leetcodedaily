package dec.weekly.lc;

import java.util.HashMap;
import java.util.Map;

public class W12252 {

    public static void main(String[] args) {
        System.out.println(takeCharacters("ccbabcc", 1));
    }

    public static int takeCharacters(String s, int k) {
        if (k == 0) return 0;
        int L = 0, R = 0;
        Map<Character, Integer> map = new HashMap<>();
        int ans = Integer.MAX_VALUE;
        while (L <= R && R < s.length()) {
            if (map.get('a') != null && map.get('a') >= k &&
                    map.get('b') != null && map.get('b') >= k &&
                    map.get('c') != null && map.get('c') >= k) break;
            for (int i = L; i <= R ; i++) {
                map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
            }
            if (map.get('a') != null && map.get('a') >= k &&
                    map.get('b') != null && map.get('b') >= k &&
                    map.get('c') != null && map.get('c') >= k) break;
        }
        return R - L + 1;
    }

    public static int takeCharacters2(String s, int k) {
        if (k == 0) return 0;
        String s2 = s + s;
        Map<Character, Integer> map = new HashMap<>();
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < s2.length(); i++) {
            int res = 0;
            for (int j = i; j < s2.length(); j++) {
                if (map.get('a') != null && map.get('a') >= k &&
                        map.get('b') != null && map.get('b') >= k &&
                        map.get('c') != null && map.get('c') >= k) break;
                else {
                    map.put(s2.charAt(j), map.getOrDefault(s2.charAt(j), 0) + 1);
                    res++;
                }
            }
            if (map.get('a') != null && map.get('a') >= k &&
                    map.get('b') != null && map.get('b') >= k &&
                    map.get('c') != null && map.get('c') >= k)
                ans = Math.min(ans, res);
            map = new HashMap<>();
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }



}
