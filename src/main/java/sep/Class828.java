package sep;

import java.util.*;

public class Class828 {

    public static void main(String[] args) {
        System.out.println(uniqueLetterString("LEETCODE"));
    }

    public static int uniqueLetterString(String s) {
        Map<Character, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (!map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), new ArrayList<>());
                map.get(s.charAt(i)).add(-1); // -1
            }
            map.get(s.charAt(i)).add(i);
        }

        int res = 0;
        for (Map.Entry<Character, List<Integer>> entry : map.entrySet()) {
            List<Integer> list = entry.getValue();
            list.add(s.length()); //越界位置
            for (int i = 1; i < list.size() - 1; i++) {
                res += (list.get(i) - list.get(i - 1)) * (list.get(i + 1) - list.get(i));
            }
        }
        return res;
    }

    public static int uniqueLetterString2(String s) {
        int len = 1;
        int ans = 0;
        while (len <= s.length()) {
            int L = 0;
            int k = L;
            int R = L;
            while (k <= s.length() && (R = k + len) <= s.length()) {
                String sub = k == s.length() ? s.substring(k - 1) : s.substring(k, R);
                Set<Character> set = new HashSet<>();
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < sub.length(); i++) {
                    if (!set.contains(sub.charAt(i))) {
                        set.add(sub.charAt(i));
                    }
                    else {
                        sub = sub.replaceAll(String.valueOf(sub.charAt(i)), " ");
                    }
                }
                ans += sub.replaceAll(" ", "").length();
                k++;
            }
            len++;
        }
        return ans;
    }


}
