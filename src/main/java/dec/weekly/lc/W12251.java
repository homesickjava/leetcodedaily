package dec.weekly.lc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class W12251 {

    public static void main(String[] args) {
        String[] words = new String[]{"i","eat","leetcode"};
        System.out.println(closetTarget(words, "ate", 0));
    }

    public static int closetTarget(String[] words, String target, int startIndex) {
        int res = Integer.MAX_VALUE;
        int n = words.length;
        String[] arr = new String[2 * n];
        for (int i = 0; i < 2 * n; i++) {
            arr[i] = words[i % n];
        }
        Map<String, List<Integer>> map = new HashMap<>();
        map.put(target, new ArrayList<>());
        for (int i = 0; i < 2 * n; i++) {
            if (arr[i].equals(target))
                map.get(arr[i]).add(i);
        }
        for (Map.Entry<String, List<Integer>> entry : map.entrySet()) {
            List<Integer> list = entry.getValue();
            for (int k : list) {
                res = Math.min(res, Math.abs(k - startIndex));
                res = Math.min(res, Math.abs(k - (n + startIndex)));
            }
        }
        return res == Integer.MAX_VALUE ? -1 : res;
    }


}
