package lambda.HashMapOrderForMultIArr;

import java.util.*;

public class HashMapGetFirstOfPQ {

    public static void main(String[] args) {

    }

    public static List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        HashMap<String, PriorityQueue<Integer>> map = new HashMap<>();
        HashMap<String, Integer> count = new HashMap<>();
        for (int i = 0; i < creators.length; i++) {
            map.computeIfAbsent(creators[i], t -> new PriorityQueue<>((a, b) ->
                    views[a] == views[b] ? ids[a].compareTo(ids[b]) : views[a] - views[b]
                    )).offer(i);
            count.putIfAbsent(creators[i], count.getOrDefault(creators[i], 0 ) + views[i]);
        }

        List<List<String>> ans = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : count.entrySet()) {
            ans.add(List.of(entry.getKey(), ids[map.get(entry.getKey()).peek()]));
        }
        return ans;
    }
}
