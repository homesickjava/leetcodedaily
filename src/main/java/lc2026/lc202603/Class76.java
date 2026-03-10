package lc2026.lc202603;

import java.util.*;

public class Class76 {

    public static void main(String[] args) {
        String s = "ADOBECODEBANC", t = "ABC";
        System.out.println(minWindow(s, t));
    }

    public static String minWindow(String s, String t) {
        String str = s.toUpperCase(), mapper = t.toUpperCase();
        String ans = "";
        int[] tChars = new int[26];
        for (char c : mapper.toCharArray()) {
            tChars[c - 'A']++;
        }
        int l = 0, cnt = 0;
        while (l < str.length() && tChars[str.charAt(l) - 'A'] == 0) l++;
        int r = l;
        int[] win = new int[26];
        while (l <= r && r < str.length()) {
            char c = str.charAt(r);
            r++;
            if (tChars[c - 'A'] > 0) {
                win[c - 'A']++;
                cnt++;
            }
            if (cnt >= mapper.length()) {
                int p = 0;
                while (p < 26 && win[p] >= tChars[p]) p++;
                if (p == 26) {
                    if (ans.isEmpty() || r - l < ans.length()) {
                        ans = s.substring(l, r);
                    }
                }
                win[str.charAt(l) - 'A']--;
                l++; while (l < str.length() && win[str.charAt(l) - 'A'] == 0) l++;
                cnt--;
            }
        }
        return ans;
    }

}
