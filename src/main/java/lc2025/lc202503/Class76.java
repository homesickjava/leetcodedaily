package lc2025.lc202503;

import java.util.*;

public class Class76 {

    public static void main(String[] args) {
        String s = "ab", t = "b";
        System.out.println(minWindow(s, t));
    }

    public static String minWindow(String s, String t) {
        Map<Character, Integer> mapT = new HashMap<>();
        Map<Character, Integer> mapS = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            mapT.put(c, mapT.getOrDefault(c, 0) + 1);
        }
        int N = s.length();
        int left = 0, right = left, minLen = Integer.MAX_VALUE;
        String res = "";
        Map<Character, Integer> pos = new HashMap<>();
        LinkedList<Character> queue = new LinkedList<>();
        while (right < N) {
            char c = s.charAt(right);
            if (mapT.containsKey(c)) {
                queue.add(c);
                pos.put(c, right);
                mapS.put(c, mapS.getOrDefault(c, 0) + 1);
                while (left <= right && getF(mapT, mapS)) {
                    if (minLen > right - left + 1) {
                        minLen = right - left + 1;
                        res = s.substring(left, right + 1);
                    }
                    char preC = s.charAt(left);
                    if (mapS.containsKey(s.charAt(left))) {
                        mapS.put(preC, mapS.get(preC) - 1);
                    }
                    left++;
                }
            }
            right++;
        }
        return res;
    }

    public static boolean getF(Map<Character, Integer> mapT, Map<Character, Integer> mapS) {
        boolean f = true;
        for (char k : mapT.keySet()) {
            if (!mapS.containsKey(k) || mapS.get(k) < mapT.get(k)) {
                f = false;
                break;
            }
        }
        return f;
    }
}
