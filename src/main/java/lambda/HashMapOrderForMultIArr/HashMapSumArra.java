package lambda.HashMapOrderForMultIArr;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapSumArra {

    public static void main(String[] args) {

    }

    public static List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        Map<String, Integer> count = new HashMap<>();
        for (int i = 0; i < creators.length; i++) {
            count.putIfAbsent(creators[i], count.getOrDefault(creators[i], 0) + views[i]);
        }
        return null;
    }

}
