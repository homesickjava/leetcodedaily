package sep;

import java.util.HashMap;
import java.util.Map;

public class NewCode1 {

    public static void main(String[] args) {
        System.out.println(minOperations("abab"));
    }

    public static int minOperations (String str) {
        // write code here
        char arr[] = str.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        int ans = 0;
        for (char c : arr) {
            if (!map.containsKey(c)) {
                map.put(c, 1);
            } else {
                ans++;
                map.remove(c);
            }
        }
        int rest = 0;
        for (char k : map.keySet()) {
            int v = map.get(k);
            ans += v/2;
            if (v % 2 != 0) {
                rest++;
            }
        }
        if ((ans + rest) <= 26) {
            return ans;
        } else {
            return ans + ((ans + rest) / 26);
        }
    }
}
