package mode.hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class HashMapDualmap_Comparator extends HashMap<String, TreeSet<String>>{

        private Map<String, Map.Entry<String, Integer>> map = new HashMap<>();

        public void init(String[] foods, String[] cuisines, int[] ratings) {
            int n = foods.length;
            for (int i = 0; i < n; i++) {
                map.put(foods[i], Map.entry(cuisines[i], ratings[i]));
                //使用map自带的比较器进行比较
                computeIfAbsent(cuisines[i],
                        t -> new TreeSet<String>((o, p) -> map.get(o).getValue().equals(map.get(p).getValue()) ?
                                o.compareTo(p) : map.get(p).getValue() - map.get(o).getValue())
                ).add(foods[i]);
            }
        }

        public void changeRating(String food, int newRating) {
            get(map.get(food).getKey()).remove(food);
            map.put(food, Map.entry(map.get(food).getKey(), newRating));
            get(map.get(food).getKey()).add(food);
        }

        public String highestRated(String cuisine) {
            return get(cuisine).first();
        }

}
