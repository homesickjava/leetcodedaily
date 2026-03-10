package oct;

import java.util.*;

public class Race10074 {

    public static void main(String[] args) {
        String []words = new String[]{"hold","engineer","cost","level"};
        System.out.println(Leetcode(words));
    }
    /**
     * 例如：从 example 中取出字母 a，需要消耗代币 2*4=8，字母取出后单词变为 exmple；
     * 再从中取出字母 m，需要消耗代币 2*3=6，字母取出后单词变为 exple；
     *
     * 请返回取得 helloleetcode 这些字母需要消耗代币的 最少 数量。如果无法取得，返回 -1。
     */
    public static int Leetcode(String[] words) {
        int ans = 0;
        String s = "helloleetcode";
        Map<Character, PriorityQueue<Integer>> map = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            for (int j = 0; j < w.length(); j++) {
                if (s.indexOf(w.charAt(j)) >= 0) {
                    if (!map.containsKey(w.charAt(j))) {
                        PriorityQueue<Integer> queue = new PriorityQueue<>();
                        queue.add((j - 0) * (w.length() - 1 - j));
                        map.put(w.charAt(j), queue);
                    } else {
                        PriorityQueue<Integer> queue = map.get(w.charAt(j));
                        queue.add((j - 0) * (w.length() - 1 - j));
                        map.put(w.charAt(j), queue);
                    }
                }
            }
        }
        for (char c : s.toCharArray()) {
            ans += map.get(c).poll();
        }
        return ans;
    }

}
