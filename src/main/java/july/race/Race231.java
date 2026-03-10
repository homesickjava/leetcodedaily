package july.race;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Race231 {

    public static void main(String[] args) {
        int[] ranks = new int[]{10,10,2,12,9};
        char[] suits = new char[]{'a','b','c','a','d'};
        System.out.println(bestHand(ranks, suits));
    }

    public static String bestHand(int[] ranks, char[] suits) {
        int n = ranks.length;
        Map<Character, Integer> map = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (!map.containsKey(suits[i])) {
                map.put(suits[i], 1);
            } else {
                map.put(suits[i], map.get(suits[i]) + 1);
            }
            if (!map2.containsKey(ranks[i]))
                map2.put(ranks[i], 1);
            else
                map2.put(ranks[i], map2.get(ranks[i]) + 1);
        }

        Map<Character, Integer> finalMap = new LinkedHashMap<>();
        map.entrySet().stream()
                .sorted(Map.Entry.<Character, Integer>comparingByValue().reversed())
                .forEachOrdered(e->finalMap.put(e.getKey(), e.getValue()));

        Map<Integer, Integer> finalMap2 = new LinkedHashMap<>();
        map2.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .forEachOrdered(e->finalMap2.put(e.getKey(), e.getValue()));

        for (char c : finalMap.keySet()) {
            if (finalMap.get(c) == 5)
                return "Flush";
        }

        for (int k : finalMap2.keySet()) {
            if (finalMap2.get(k) >= 3)
                return "Three of a Kind";
            else if (finalMap2.get(k) >= 2)
                return "Pair";
            else
                return "High Card";
        }
        return "aaaaaaaaaaaaa";
    }

}
