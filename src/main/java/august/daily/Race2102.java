package august.daily;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Race2102 {

    public static void main(String[] args) {
        System.out.println(largestPalindromic("846853515384906866969100"));
    }

    public static String largestPalindromic(String num) {
        char arr[] = num.toCharArray();
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int k = Integer.parseInt(String.valueOf(arr[i]));
            if (!map.containsKey(k)) {
                map.put(k, 1);
            } else {
                map.put(k, map.get(k) + 1);
            }
        }
        Map<Integer, Integer> finalMap = new LinkedHashMap<>();
        map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByKey().reversed())
                .forEachOrdered(e->finalMap.put(e.getKey(), e.getValue()));
        StringBuilder sb = new StringBuilder();
        int maxC = 0;
        for (int k : finalMap.keySet()) {
            if (finalMap.get(k) >= 2) {
                int m = finalMap.get(k);
                while (m > 1) {
                    sb.append(k);
                    m -= 2;
                }
                if (m == 1) {
                    maxC = Math.max(maxC, k);
                }
            } else {
                maxC = Math.max(maxC, k);
            }
        }
        String temp = sb.toString();
        while (temp.indexOf("0") == 0) {
            temp = temp.substring(1);
        }
        String reverse = new StringBuilder(temp).reverse().toString();
        StringBuilder ans = new StringBuilder();
        ans.append(temp).append(maxC).append(reverse);
        return ans.toString();
    }

}
