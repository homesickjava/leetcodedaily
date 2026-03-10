package lc2026.lc202603;

import java.util.*;

public class Class30 {

    public static void main(String[] args) {
        String s = "wordgoodgoodgoodbestword",
                words[] = new String[]{"word","good","best","word"};
        List<Integer> list = findSubstring(s, words);
        for (Integer i : list) {
            System.out.println(i);
        }
    }

    public static List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans = new  ArrayList<>();
        if (s == null || words == null || words.length == 0) return ans;

        int wordLen = words[0].length();
        int wordCnt = words.length;
        int totalLen = wordLen * wordCnt;
        int sLen = s.length();
        Map<String, Integer> cntMap = new HashMap<>();
        if (sLen < totalLen) return ans;
        for (String word : words) {
            cntMap.put(word, cntMap.getOrDefault(word, 0) + 1);
        }

        for (int i = 0; i < wordLen; i++) {
            int l = i, r = i, count = 0;
            Map<String, Integer> currentMap = new HashMap<>();
            while (r + wordLen <= sLen) {
                String rightStr = s.substring(r, r + wordLen);
                r += wordLen;
                if (!cntMap.containsKey(rightStr)) {
                    l = r;
                    currentMap.clear();
                    count = 0;
                    continue;
                }

                currentMap.put(rightStr, currentMap.getOrDefault(rightStr, 0) + 1);
                count++;

                while (currentMap.get(rightStr) > cntMap.get(rightStr)) {
                    String leftStr = s.substring(l, l + wordLen);
                    currentMap.put(leftStr, currentMap.get(leftStr) - 1);
                    count--;
                    l += wordLen;
                }

                if (count == wordCnt) {
                    ans.add(l);
                }
            }
        }
        return ans;
    }

}
