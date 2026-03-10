package nov;

import java.util.*;

public class Class791 {

    public static void main(String[] args) {
        System.out.println(customSortString("awjeuldzxknyocsrfpvq", "itnmbfynwuktoeulvfrjowqqnburnvendrafgfcgjiaovffzoxocsonpxmuqfhluzhaiuvldldvrcvofsfnaqfxrdnkvoguxqbke"));
    }

    public static String customSortString(String order, String s) {
        int n = order.length();
        int v[] = new int[26];
        for (int i = 0; i < n; i++) {
            v[order.charAt(i) - 'a'] = i;
        }
        Character aRR[] = new Character[s.length()];
        for (int i = 0; i < s.length(); i++) {
            aRR[i] = s.charAt(i);
        }
        Arrays.sort(aRR, (a, b) ->
                v[a - 'a'] - v[b - 'a']
        );
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < aRR.length; i++) {
            ans.append(aRR[i]);
        }
        return ans.toString();
    }

    public static String customSortString2(String order, String s) {
        int n = order.length();
        int v[] = new int[26];
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(order.charAt(i), i);
            v[order.charAt(i) - 'a'] = i;
        }
        Character aRR[] = new Character[s.length()];
        int idx = 0;
        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i)))
                aRR[idx++] = s.charAt(i);
        }
        for (int i = 0; i < s.length(); i++) {
            if (!map.containsKey(s.charAt(i)))
                aRR[idx++] = s.charAt(i);
        }
        Arrays.sort(aRR, (a, b) ->
                map.get(a) == null || map.get(b) == null
                ? a - b : map.get(a) - map.get(b)
        );
        Arrays.sort(aRR, (a, b) ->
                v[a - 'a'] - v[b - 'a']
                );
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < aRR.length; i++) {
            ans.append(aRR[i]);
        }
        return ans.toString();
    }

}
