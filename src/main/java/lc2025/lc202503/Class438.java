package lc2025.lc202503;

import java.util.*;

public class Class438 {

    public static void main(String[] args) {
        String s = "aaaaaaaaaa", p = "aaaaaaaaaaaaa";
        List<Integer> res = findAnagrams(s, p);
        for (int k : res) System.out.println(k);
    }

    public static List<Integer> findAnagrams(String s, String p) {
        char[] pchars = p.toCharArray();
        char[] schars = s.toCharArray();
        int M = schars.length, N = pchars.length;
        Map<Character, Integer> pmap = new HashMap<>();
        List<Integer> res = new ArrayList<>();
        if (M < N) return res;
        for (int i = 0; i < N; i++) {
            pmap.put(pchars[i], pmap.getOrDefault(pchars[i], 0) + 1);
        }
        int arr[] = new int[26];
        for (int i = 0; i < N; i++) {
            arr[schars[i] - 'a']++;
        }
        if (isMatch(arr, pmap)) res.add(0);
        for (int i = 0; i < M; i++) {
            if (i + N < M) {
                arr[schars[i] - 'a']--;
                arr[schars[i + N] - 'a']++;
                if (isMatch(arr, pmap)) res.add(i + 1);
            }
        }
        return res;
    }

    public static boolean isMatch(int arr[], Map<Character, Integer> pmap) {
        for (int i = 0; i < 26; i++) {
            char c = (char) (i + 'a');
            if (arr[i] > 0 && (!pmap.containsKey(c) || pmap.get(c) != arr[i])) return false;
        }
        return true;
    }
}
