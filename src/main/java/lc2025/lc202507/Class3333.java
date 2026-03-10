package lc2025.lc202507;

import java.util.HashMap;
import java.util.Map;

public class Class3333 {

    public static void main(String[] args) {

    }

    public int possibleStringCount(String word, int k) {
        int res = 0;
        int ini = word.length() == 0 ? 0 : 1;
        char last = word.charAt(0);
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
            if (c != last) ini++;
        }
        for (int i = 0; i < word.length(); i++) {

        }

        return res;
    }
};