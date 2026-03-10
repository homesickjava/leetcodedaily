package oct;

import java.util.*;
import java.util.stream.IntStream;

public class Race10291 {

    public static void main(String[] args) {
        String[] words = new String[]{"aaa","bob","ccc","ddd"};
//        System.out.println(oddString(words));
    }
/*
    public static String oddString(String[] words) {
        HashMap<List<Integer>, List<String>> map = new HashMap<>();
        for (String word : words) {
            map.computeIfAbsent(
                    IntStream.range(1, word.length()).map(o -> word.charAt(o) - word.charAt(o - 1)).boxed().toList(),
                    t -> new ArrayList<>()).add(word);
        }
        for (List<String> list : map.values()) {
            if (list.size() == 1) {
                return list.get(0);
            }
        }
        return "";
    }

    public static String oddString3(String[] words) {
        HashMap<List<Integer>, List<String>> map = new HashMap<>();
        for (String s : words) {
            map.computeIfAbsent(
                    IntStream.range(1, s.length()).map((o) -> s.charAt(o) - s.charAt(o - 1)).boxed().toList(),
                    t -> new ArrayList<>()).add(s);
        }
        for (List<String> list : map.values()) {
            if (list.size() == 1) {
                return list.get(0);
            }
        }
        return "";
    }

    public static String oddString2(String[] words) {
        if (words == null) {
            return null;
        }
        int N = words.length;
        int M = words[0].length();
        char arr[][] = new char[N][M];
        String[] tmp = new String[N];
        for (int i = 0; i < N; i++) {
            arr[i][0] = (char)('a');
            for (int j = 1; j < M; j++) {
                arr[i][j] = (char)((int)(arr[i][j - 1]) + (words[i].charAt(j) - words[i].charAt(j - 1)));
            }
            tmp[i] = String.valueOf(arr[i]);
        }
        String ans = tmp[0];
        Map<String, Integer> map = new HashMap<>();
        map.put(tmp[0], 1);
        Set<String> set = new HashSet<>();
        set.add(tmp[0]);
        for (int i = 1; i < tmp.length; i++) {
            if (!map.containsKey(tmp[i])) {
                map.put(tmp[i], 1);
                set.add(words[i]);
            } else {

                set.remove(tmp[i]);
            }
        }
        for (String k : set) {
            return k;
        }
        return "";
    }
*/
}
